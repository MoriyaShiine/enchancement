package moriyashiine.enchancement.client.reloadlistener;

import com.mojang.blaze3d.platform.NativeImage;
import moriyashiine.enchancement.common.Enchancement;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureContents;
import net.minecraft.client.renderer.texture.TextureProvider;
import net.minecraft.client.renderer.texture.TextureResources;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

/**
 * @author Originally UpcraftLP (<a href="https://github.com/UpcraftLP">https://github.com/UpcraftLP</a>), adapted since creation by MoriyaShiine
 */
public class FrozenReloadListener implements ResourceManagerReloadListener {
	public static final FrozenReloadListener INSTANCE = new FrozenReloadListener();
	public static final Identifier ID = Enchancement.id("frozen");

	private static final Map<Identifier, Identifier> TEXTURE_CACHE = new HashMap<>();

	@Override
	public void onResourceManagerReload(ResourceManager manager) {
		// make sure resourcepack changes affect frozen entities
		TEXTURE_CACHE.keySet().forEach(id -> Minecraft.getInstance().getTextureManager().release(id));
		TEXTURE_CACHE.clear();
	}

	public Identifier getTexture(Identifier original) {
		// generate a suitably sized texture on the fly, if it doesn't exist in cache already
		return TEXTURE_CACHE.computeIfAbsent(original, id -> {
			ResourceManager resourceManager = Minecraft.getInstance().getResourceManager();
			try (NativeImage tex = loadNative(resourceManager, id)) {
				Identifier textureID = Enchancement.id(String.format("textures/generated/frozen_%sx%s", tex.getWidth(), tex.getHeight()));
				Minecraft.getInstance().getTextureManager().registerProvider(textureID, new IceTextureProvider(tex.getWidth(), tex.getHeight()));
				return textureID;
			} catch (IOException exception) {
				Enchancement.LOGGER.warn("Unable to generate frozen texture for {}", original, exception);
				return original;
			}
		});
	}

	/**
	 * load the NativeImage for a given MC texture
	 */
	private static NativeImage loadNative(ResourceManager resourceManager, Identifier identifier) throws IOException {
		return TextureContents.load(resourceManager, identifier).image();
	}

	private record IceTextureProvider(int ogWidth, int ogHeight) implements TextureProvider<TextureContents, TextureResources> {
		private static final Identifier PACKED_ICE_TEXTURE = Identifier.withDefaultNamespace("textures/block/packed_ice.png");
		private static final boolean DEBUG_TEXTURES = Boolean.getBoolean(Enchancement.MOD_ID + ".debug_frozen_textures");

		/**
		 * create a new texture of width x height by repeating the source texture in a grid-like fashion
		 */
		@Override
		public TextureContents prepareState(ResourceManager resourceManager, Identifier identifier) throws IOException {
			NativeImage srcTex = loadNative(resourceManager, PACKED_ICE_TEXTURE);
			if (srcTex.getWidth() == 0 || srcTex.getHeight() == 0) {
				throw new IllegalStateException(String.format("bad resourcepack, texture for %s was %sx%s, this is not allowed!", PACKED_ICE_TEXTURE, srcTex.getWidth(), srcTex.getHeight()));
			}
			int width = ogWidth();
			int height = ogHeight();
			// only apply to properly scaled textures
			if (ogWidth() % 16 == 0 && ogHeight() % 16 == 0) {
				// if there is a resource pack with larger than 16x textures, scale the result texture resolution accordingly
				width = srcTex.getWidth() * (ogWidth() / 16);
				height = srcTex.getHeight() * (ogHeight() / 16);
			}
			NativeImage destTex = new NativeImage(width, height, false);
			// manually write each pixel of the target texture
			// this bypasses having to deal with shaders, and should™ be fine for reasonably sized textures
			// (TL;DR: if someone has a 16384x16384 resource pack they're expected to have a computer that can copy a
			// few of these textures on the CPU just fine)
			for (int dx = 0; dx < width; dx++) {
				for (int dy = 0; dy < height; dy++) {
					destTex.setPixel(dx, dy, srcTex.getPixel(dx % srcTex.getWidth(), dy % srcTex.getHeight()));
				}
			}
			// if in debug mode, output generated textures to the current game directory
			if (DEBUG_TEXTURES) {
				try {
					Path dir = FabricLoader.getInstance().getGameDir().resolve(Enchancement.MOD_ID + "_debug");
					Files.createDirectories(dir);
					Path output = dir.resolve(String.format("frozen_%sx%s.png", width, height));
					destTex.writeToFile(output);
				} catch (IOException exception) {
					// print stacktrace but keep the game running
					Enchancement.LOGGER.warn(exception.getLocalizedMessage());
				}
			}
			return new TextureContents(destTex, null);
		}

		@Override
		public TextureContents missingState() {
			return TextureContents.createMissing();
		}

		@Override
		public TextureResources createTexture(TextureContents state, Identifier identifier) {
			return TextureResources.from2dImage(identifier::toString, state.image());
		}

		@Override
		public void dumpContents(Identifier identifier, Path outputDirectory, TextureResources texture) {
			texture.dumpContents(identifier, outputDirectory);
		}

		@Override
		public void releaseTexture(TextureResources texture) {
			texture.close();
		}
	}
}
