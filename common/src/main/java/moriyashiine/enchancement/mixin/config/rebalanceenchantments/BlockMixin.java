package moriyashiine.enchancement.mixin.config.rebalanceenchantments;

import com.llamalad7.mixinextras.sugar.Local;
import moriyashiine.enchancement.common.EnchancementConfig;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(Block.class)
public class BlockMixin {
	@ModifyVariable(method = "getDrops", at = @At("HEAD"), argsOnly = true)
	private static ItemInstance enchancement$rebalanceEnchantments(ItemInstance tool, @Local(argsOnly = true) ServerLevel level, @Local(argsOnly = true) @Nullable Entity breaker) {
		if (EnchancementConfig.rebalanceEnchantments && breaker != null && breaker.isShiftKeyDown() && tool instanceof ItemStack stack) {
			Holder<Enchantment> silkTouch = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SILK_TOUCH);
			if (EnchantmentHelper.getItemEnchantmentLevel(silkTouch, stack) > 0) {
				ItemStack copy = stack.copy();
				EnchantmentHelper.updateEnchantments(copy, enchantments -> enchantments.set(silkTouch, 0));
				return copy;
			}
		}
		return tool;
	}
}
