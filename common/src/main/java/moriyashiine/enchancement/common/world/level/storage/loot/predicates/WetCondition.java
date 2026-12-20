package moriyashiine.enchancement.common.world.level.storage.loot.predicates;

import com.mojang.serialization.MapCodec;
import moriyashiine.enchancement.common.init.EnchancementLootConditionTypes;
import net.minecraft.util.context.ContextKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.ValidationContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

import java.util.Set;

public class WetCondition implements LootItemCondition.ContextUser {
	public static final WetCondition INSTANCE = new WetCondition();
	public static final MapCodec<WetCondition> CODEC = MapCodec.unit(INSTANCE);

	private WetCondition() {
	}

	@Override
	public MapCodec<WetCondition> codec() {
		return EnchancementLootConditionTypes.WET;
	}

	@Override
	public Set<ContextKey<?>> requiredContextParams() {
		return Set.of(LootContextParams.THIS_ENTITY);
	}

	@Override
	public boolean test(LootContext context) {
		Entity entity = context.getOptional(LootContextParams.THIS_ENTITY);
		if (entity == null) {
			return false;
		}
		return entity.isInWaterOrRain();
	}

	@Override
	public void validate(ValidationContext context) {
	}
}
