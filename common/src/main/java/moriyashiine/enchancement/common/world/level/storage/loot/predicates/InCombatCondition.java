package moriyashiine.enchancement.common.world.level.storage.loot.predicates;

import com.mojang.serialization.MapCodec;
import moriyashiine.enchancement.common.event.internal.InCombatEvent;
import moriyashiine.enchancement.common.init.EnchancementLootConditionTypes;
import net.minecraft.util.context.ContextKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.ValidationContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

import java.util.Set;

public class InCombatCondition implements LootItemCondition.ContextUser {
	public static final InCombatCondition INSTANCE = new InCombatCondition();
	public static final MapCodec<InCombatCondition> CODEC = MapCodec.unit(INSTANCE);

	private InCombatCondition() {
	}

	@Override
	public MapCodec<InCombatCondition> codec() {
		return EnchancementLootConditionTypes.IN_COMBAT;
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
		return InCombatEvent.COMBAT_TICKS.getOrDefault(entity.getUUID(), 0) > 0;
	}

	@Override
	public void validate(ValidationContext context) {
	}
}
