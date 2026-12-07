package moriyashiine.enchancement.common;

import eu.midnightdust.lib.config.MidnightConfig;
import moriyashiine.enchancement.client.gui.screens.inventory.tooltip.StoredEnchantmentsTooltipComponent;
import moriyashiine.enchancement.common.util.config.DisableDurabilityMode;
import moriyashiine.enchancement.common.util.config.OverhaulMode;

import java.util.Arrays;
import java.util.List;

public class EnchancementConfig extends MidnightConfig {
	@Entry
	public static List<String> disallowedEnchantments = Arrays.asList(
			"minecraft:aqua_affinity",
			"minecraft:bane_of_arthropods",
			"minecraft:binding_curse",
			"minecraft:blast_protection",
			"minecraft:breach",
			"minecraft:density",
			"minecraft:depth_strider",
			"minecraft:efficiency",
			"minecraft:feather_falling",
			"minecraft:fire_protection",
			"minecraft:flame",
			"minecraft:fortune",
			"minecraft:frost_walker",
			"minecraft:impaling",
			"minecraft:infinity",
			"minecraft:knockback",
			"minecraft:looting",
			"minecraft:loyalty",
			"minecraft:lure",
			"minecraft:mending",
			"minecraft:multishot",
			"minecraft:piercing",
			"minecraft:power",
			"minecraft:projectile_protection",
			"minecraft:protection",
			"minecraft:punch",
			"minecraft:quick_charge",
			"minecraft:respiration",
			"minecraft:sharpness",
			"minecraft:smite",
			"minecraft:soul_speed",
			"minecraft:sweeping_edge",
			"minecraft:swift_sneak",
			"minecraft:thorns",
			"minecraft:unbreaking",
			"minecraft:vanishing_curse"
	);
	@Entry
	public static boolean invertedList = false;

	@Entry
	public static OverhaulMode overhaulEnchanting = OverhaulMode.CHISELED;
	@Entry
	public static boolean enchantedBookGrinding = true;

	@Entry
	public static boolean levellessEnchantments = true;
	@Entry(min = 0)
	public static int enchantmentLimit = 1;

	@Entry
	public static DisableDurabilityMode disableDurability = DisableDurabilityMode.ALL;
	@Entry
	public static boolean enhanceMobs = true;
	@Entry
	public static boolean rebalanceConsumables = true;
	@Entry
	public static boolean rebalanceEffects = true;
	@Entry
	public static boolean rebalanceEnchantments = true;
	@Entry
	public static boolean rebalanceEquipment = true;
	@Entry
	public static boolean rebalanceProjectiles = true;
	@Entry
	public static boolean toggleablePassives = true;

	@Entry(min = 0)
	public static int coyoteBiteTicks = 3;
	@Entry(min = 0, max = 1)
	public static float weaponEffectCooldownRequirement = 0.7F;

	@Entry(min = 1)
	public static int maxFellTreesBlocks = 1024;
	@Entry(min = 1)
	public static int maxFellTreesHorizontalLength = 11;
	@Entry(min = 1)
	public static int maxMineOreVeinsBlocks = 64;

	@Entry
	public static boolean fixVanillaBugs = true;

	@Entry(category = "client")
	public static boolean enchantmentDescriptions = true;
	@Entry(category = "client")
	public static boolean coloredEnchantmentNames = true;
	@Entry(category = "client")
	public static boolean chiseledBookshelfPeeking = true;
	@Entry(category = "client")
	public static boolean invertedBounce = false;
	@Entry(category = "client")
	public static boolean doublePressDirectionBurst = false;
	@Entry(category = "client")
	public static boolean inputlessDirectionBurst = false;

	public static int encode() {
		StringBuilder builder = new StringBuilder();
		for (String value : disallowedEnchantments) {
			builder.append(value);
		}
		String encoding = builder.toString() +
				invertedList +
				overhaulEnchanting + enchantedBookGrinding +
				levellessEnchantments + enchantmentLimit +
				disableDurability +
				enhanceMobs +
				rebalanceConsumables + rebalanceEffects + rebalanceEnchantments + rebalanceEquipment + rebalanceProjectiles +
				toggleablePassives +
				coyoteBiteTicks + weaponEffectCooldownRequirement +
				maxFellTreesBlocks + maxFellTreesHorizontalLength + maxMineOreVeinsBlocks +
				fixVanillaBugs;
		return encoding.hashCode();
	}

	@Override
	public void writeChanges() {
		super.writeChanges();
		if (Enchancement.isLoaded) {
			StoredEnchantmentsTooltipComponent.clearIconCache();
		}
	}

	static {
		// need to do this before mod init since I mixin into certain things before then
		MidnightConfig.register(Enchancement.MOD_ID, EnchancementConfig.class);
	}
}
