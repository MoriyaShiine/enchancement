package moriyashiine.enchancement.common.component.entity.enchantmenteffectcomponenttype;

import moriyashiine.enchancement.client.EnchancementClient;
import moriyashiine.enchancement.common.EnchancementConfig;
import moriyashiine.enchancement.common.init.EnchancementEnchantmentEffectComponentTypes;
import moriyashiine.enchancement.common.init.EnchancementEntityComponents;
import moriyashiine.enchancement.common.init.EnchancementSoundEvents;
import moriyashiine.enchancement.common.payload.BoostInFluidC2SPayload;
import moriyashiine.enchancement.common.util.EnchancementUtil;
import moriyashiine.strawberrylib.api.module.SLibClientUtils;
import moriyashiine.strawberrylib.api.module.SLibUtils;
import moriyashiine.strawberrylib.api.objects.enums.SubmersionGate;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BubbleColumnUpParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.nautilus.AbstractNautilus;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jspecify.annotations.Nullable;
import org.ladysnake.cca.api.v3.component.sync.AutoSyncedComponent;
import org.ladysnake.cca.api.v3.component.tick.CommonTickingComponent;

import java.util.Arrays;

public class BoostInFluidComponent implements AutoSyncedComponent, CommonTickingComponent {
	private final LivingEntity obj;
	private boolean shouldBoost = false;
	private float boost = 0;
	private int damageTicks = 0;

	private boolean hasBoost = false;
	@Nullable
	private SubmersionGate currentSubmersion = null;

	public BoostInFluidComponent(LivingEntity obj) {
		this.obj = obj;
	}

	@Override
	public void readData(ValueInput input) {
		shouldBoost = input.getBooleanOr("ShouldBoost", false);
		boost = input.getFloatOr("Boost", 0);
		damageTicks = input.getIntOr("DamageTicks", 0);
	}

	@Override
	public void writeData(ValueOutput output) {
		output.putBoolean("ShouldBoost", shouldBoost);
		output.putFloat("Boost", boost);
		output.putInt("DamageTicks", 0);
	}

	@Override
	public void tick() {
		float boostStrength = EnchancementUtil.getValue(EnchancementEnchantmentEffectComponentTypes.BOOST_IN_FLUID, obj, 0);
		hasBoost = boostStrength > 0;
		currentSubmersion = null;
		if (hasBoost()) {
			if (damageTicks > 0) {
				damageTicks--;
			}
			if (obj.hurtTime != 0 && (obj.getLastDamageSource() == null || !obj.getLastDamageSource().is(DamageTypeTags.NO_IMPACT))) {
				damageTicks = 10;
			}
			if (EnchancementConfig.enhanceMobs && !obj.is(EntityTypeTags.AQUATIC) && !obj.slib$isPlayer() && !obj.hasControllingPassenger()) {
				shouldBoost = !obj.level().getBlockState(BlockPos.containing(obj.getEyePosition())).isAir() && SLibUtils.isSubmerged(obj, SubmersionGate.ALL);
			}
			boolean cannotUse = obj instanceof AbstractNautilus nautilus && nautilus.getJumpCooldown() > 0;
			if (shouldBoost && damageTicks == 0 && !cannotUse) {
				currentSubmersion = getSubmersion();
				if (canUse(true)) {
					boolean submerged = SLibUtils.isSubmerged(obj, SubmersionGate.ALL);
					if (!submerged) {
						boostStrength /= 2;
						EnchancementEntityComponents.EXTENDED_WATER_TIME.get(obj).decrement(obj.level().getGameTime() % 2 == 0 ? 1 : 2);
					}
					float targetBoost = submerged ? boostStrength : boostStrength / 4;
					if (boost <= targetBoost) {
						boost = Math.min(targetBoost, boost + boostStrength / 30F);
					} else {
						boost = Math.max(targetBoost, boost - 0.025F);
					}
					if (obj.canSimulateMovement()) {
						double multiplier = submerged ? 1 : 0.95;
						if (obj instanceof AbstractNautilus) {
							obj.setDeltaMovement(obj.getHeadLookAngle().scale(Math.max(obj.getDeltaMovement().length(), boost * multiplier)));
						} else {
							obj.setDeltaMovement(obj.getDeltaMovement().x() * multiplier, Math.max(boost, obj.getDeltaMovement().y()), obj.getDeltaMovement().z() * multiplier);
						}
					}
					obj.gameEvent(GameEvent.ENTITY_ACTION);
					EnchancementUtil.resetFallDistance(obj);
					if ((obj.tickCount + obj.getId()) % 3 == 0) {
						SoundEvent sound = EnchancementSoundEvents.GENERIC_BOOST_DEFAULT;
						if (currentSubmersion == SubmersionGate.WATER_ONLY) {
							sound = EnchancementSoundEvents.GENERIC_BOOST_WATER;
						} else if (currentSubmersion == SubmersionGate.LAVA_ONLY) {
							sound = EnchancementSoundEvents.GENERIC_BOOST_LAVA;
						} else if (currentSubmersion == SubmersionGate.POWDER_SNOW_ONLY) {
							sound = EnchancementSoundEvents.GENERIC_BOOST_POWDER_SNOW;
						}
						SLibUtils.playSound(obj, sound, 1, Mth.nextFloat(obj.getRandom(), 0.9F, 1.1F));
					}
				} else {
					shouldBoost = false;
					boost = 0;
				}
			} else {
				boost = 0;
			}
		} else {
			shouldBoost = false;
			boost = damageTicks = 0;
		}
	}

	@Override
	public void clientTick() {
		tick();
		if (hasBoost()) {
			LivingEntity controllingObj = obj.getControllingPassenger() instanceof Player player ? player : obj;
			if (!controllingObj.isSpectator() && SLibClientUtils.isHost(controllingObj)) {
				boolean lastShouldBoost = shouldBoost;
				if (isPressingUseKey(controllingObj)) {
					if (canUse(false)) {
						shouldBoost = true;
					}
				} else if (shouldBoost) {
					shouldBoost = false;
				}
				if (shouldBoost != lastShouldBoost) {
					BoostInFluidC2SPayload.send(obj, shouldBoost);
				}
			}
			if (shouldBoost) {
				ParticleOptions main = ParticleTypes.SPLASH, secondary = ParticleTypes.SPLASH, tertiary = ParticleTypes.SPLASH;
				if (currentSubmersion == SubmersionGate.WATER_ONLY) {
					main = BubbleColumnUpParticleOptions.HALF_POP;
					tertiary = ParticleTypes.BUBBLE;
				} else if (currentSubmersion == SubmersionGate.LAVA_ONLY) {
					main = secondary = tertiary = ParticleTypes.LAVA;
				} else if (currentSubmersion == SubmersionGate.POWDER_SNOW_ONLY) {
					main = secondary = tertiary = ParticleTypes.SNOWFLAKE;
				}
				obj.level().addParticle(main, obj.getX(), obj.getY(), obj.getZ(), 0, 0.04, 0);
				obj.level().addParticle(main, obj.getRandomX(0.5), obj.getY() + obj.getBbHeight() / 8, obj.getRandomZ(0.5), 0, 0.04, 0);
				if (obj.level().getBlockState(obj.blockPosition().above()).isAir()) {
					for (int i = 0; i < 2; i++) {
						obj.level().addParticle(secondary, obj.getRandomX(0.5), obj.getBlockY() + 1, obj.getRandomZ(0.5), 0, 1, 0);
						obj.level().addParticle(tertiary, obj.getRandomX(0.5), obj.getBlockY() + 1, obj.getRandomZ(0.5), 0, 0.2, 0);
					}
				}
			}
		}
	}

	public void setShouldBoost(boolean shouldBoost) {
		this.shouldBoost = shouldBoost;
	}

	public boolean isBoosting() {
		return boost > 0;
	}

	public boolean hasBoost() {
		return hasBoost;
	}

	public boolean canUse(boolean ignoreBoost) {
		SlamComponent slam = EnchancementEntityComponents.SLAM.getNullable(obj);
		if (slam != null && slam.isSlamming()) {
			return false;
		}
		if (ignoreBoost || !shouldBoost) {
			if (SLibUtils.hasNormalMovement(obj, true)) {
				return SLibUtils.isSubmerged(obj, SubmersionGate.ALL) || EnchancementEntityComponents.EXTENDED_WATER_TIME.get(obj).getTicksWet() > 0;
			}
		}
		return false;
	}

	public boolean blocksAirEffects() {
		return hasBoost() && canUse(true);
	}

	private SubmersionGate getSubmersion() {
		return Arrays.stream(SubmersionGate.values()).filter(gate -> gate != SubmersionGate.ALL && SLibUtils.isSubmerged(obj, gate)).findFirst().orElse(null);
	}

	private boolean isPressingUseKey(LivingEntity controllingObj) {
		if (getSubmersion() == null) {
			return EnchancementClient.BOOST_IN_FLUID_HOVER_KEYMAPPING.isDown();
		}
		return controllingObj.jumping;
	}
}
