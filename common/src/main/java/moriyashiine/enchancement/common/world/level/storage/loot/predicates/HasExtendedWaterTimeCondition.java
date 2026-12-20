package moriyashiine.enchancement.common.world.level.storage.loot.predicates;

import com.mojang.serialization.MapCodec;
import moriyashiine.enchancement.common.component.entity.enchantmenteffectcomponenttype.ExtendedWaterTimeComponent;
import moriyashiine.enchancement.common.init.EnchancementEntityComponents;
import moriyashiine.enchancement.common.init.EnchancementLootConditionTypes;
import net.minecraft.util.context.ContextKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.ValidationContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

import java.util.Set;

public class HasExtendedWaterTimeCondition implements LootItemCondition.ContextUser {
	public static final HasExtendedWaterTimeCondition INSTANCE = new HasExtendedWaterTimeCondition();
	public static final MapCodec<HasExtendedWaterTimeCondition> CODEC = MapCodec.unit(INSTANCE);

	private HasExtendedWaterTimeCondition() {
	}

	@Override
	public MapCodec<HasExtendedWaterTimeCondition> codec() {
		return EnchancementLootConditionTypes.HAS_EXTENDED_WATER_TIME;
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
		ExtendedWaterTimeComponent extendedWaterTime = EnchancementEntityComponents.EXTENDED_WATER_TIME.getNullable(entity);
		return extendedWaterTime != null && extendedWaterTime.getTicksWet() > 0;
	}

	@Override
	public void validate(ValidationContext context) {
	}
}
