package moriyashiine.enchancement.mixin.config.disabledisallowedenchantments.internal;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import moriyashiine.enchancement.common.init.EnchancementEnchantments;
import net.minecraft.commands.arguments.ResourceArgument;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.enchantment.Enchantment;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

@Mixin(ResourceArgument.class)
public class ResourceArgumentMixin {
	@Shadow
	@Final
	public static Dynamic2CommandExceptionType ERROR_UNKNOWN_RESOURCE;

	@Shadow
	@Final
	private ResourceKey<? extends Registry<?>> registryKey;

	@ModifyReturnValue(method = "getEnchantment", at = @At("RETURN"))
	private static Holder.Reference<Enchantment> enchancement$disableDisallowedEnchantments(Holder.Reference<Enchantment> original) throws CommandSyntaxException {
		if (original.is(EnchancementEnchantments.EMPTY_KEY)) {
			throw ERROR_UNKNOWN_RESOURCE.create(original.key().identifier(), original.key().registry());
		}
		return original;
	}

	@ModifyReturnValue(method = "listSuggestions", at = @At("RETURN"))
	private CompletableFuture<Suggestions> enchancement$disableDisallowedEnchantments(CompletableFuture<Suggestions> original) throws ExecutionException, InterruptedException {
		if (registryKey == Registries.ENCHANTMENT) {
			original.get().getList().removeIf(suggestion -> suggestion.getText().equals(EnchancementEnchantments.EMPTY_KEY.identifier().toString()));
		}
		return original;
	}
}
