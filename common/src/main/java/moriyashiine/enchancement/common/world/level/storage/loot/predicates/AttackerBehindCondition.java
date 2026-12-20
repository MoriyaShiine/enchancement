package moriyashiine.enchancement.common.world.level.storage.loot.predicates;

import com.mojang.serialization.MapCodec;
import moriyashiine.enchancement.common.init.EnchancementLootConditionTypes;
import net.minecraft.util.Mth;
import net.minecraft.util.context.ContextKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.ValidationContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

import java.util.Set;

public class AttackerBehindCondition implements LootItemCondition.ContextUser {
	public static final AttackerBehindCondition INSTANCE = new AttackerBehindCondition();
	public static final MapCodec<AttackerBehindCondition> CODEC = MapCodec.unit(INSTANCE);

	private AttackerBehindCondition() {
	}

	@Override
	public MapCodec<AttackerBehindCondition> codec() {
		return EnchancementLootConditionTypes.ATTACKER_BEHIND;
	}

	@Override
	public Set<ContextKey<?>> requiredContextParams() {
		return Set.of(LootContextParams.THIS_ENTITY, LootContextParams.ATTACKING_ENTITY);
	}

	@Override
	public boolean test(LootContext context) {
		Entity entity = context.getOptional(LootContextParams.THIS_ENTITY);
		Entity attackingEntity = context.getOptional(LootContextParams.ATTACKING_ENTITY);
		if (entity == null || attackingEntity == null) {
			return false;
		}
		if (entity instanceof LivingEntity living && !living.getItemBySlot(EquipmentSlot.BODY).isEmpty()) {
			return Mth.degreesDifference(entity.getXRot(), attackingEntity.getXRot()) > 10;
		}
		return Math.abs(Mth.degreesDifference(entity.getYHeadRot(), attackingEntity.getYHeadRot())) <= 75;
	}

	@Override
	public void validate(ValidationContext context) {
	}
}
