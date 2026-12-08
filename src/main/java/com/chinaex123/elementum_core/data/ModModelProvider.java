package com.chinaex123.elementum_core.data;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.block.GlassBarBlock;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.client.model.item.DynamicFluidContainerModel;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Stream;

public class ModModelProvider extends ModelProvider {

    private static final Path ITEM_TEXTURE_ROOT =
            Path.of("src", "main", "resources", "assets", ElementumCore.MODID, "textures", "item");

    private static final Path BLOCK_TEXTURE_ROOT =
            Path.of("src", "main", "resources", "assets", ElementumCore.MODID, "textures", "block");

    private Map<String, String> textureIndex;
    private Map<String, String> blockTextureIndex;

    public ModModelProvider(PackOutput output) {
        super(output, ElementumCore.MODID);
    }

    @Override
    protected Stream<Holder<Block>> getKnownBlocks() {
        return super.getKnownBlocks()
                .<Holder<Block>>map(holder -> holder)
                .filter(holder -> !(holder.value() instanceof GlassBarBlock));
    }

    @Override
    protected Stream<Holder<Item>> getKnownItems() {
        return super.getKnownItems()
                .<Holder<Item>>map(holder -> holder)
                .filter(holder -> {
                    Identifier id = BuiltInRegistries.ITEM.getKey(holder.value());
                    return !id.getPath().equals("glass_bar") && !id.getPath().equals("large_glass_bar");
                });
    }

    @Override
    protected void registerModels(BlockModelGenerators blocks, ItemModelGenerators items) {
        for (Holder<Block> holder : getKnownBlocks().toList()) {
            Block block = holder.value();
            if (block instanceof LiquidBlock) {
                blocks.createParticleOnlyBlock(block);
                continue;
            }
            Identifier blockTexture = blockTextureOf(blockPath(block));
            if (blockTexture == null) {
                blocks.createTrivialCube(block);
            } else {
                cubeWithTexture(blocks, block, blockTexture);
            }
        }

        for (Holder<Item> holder : getKnownItems().toList()) {
            Item item = holder.value();
            if (item instanceof BlockItem) {
                continue;
            }
            String path = itemPath(item);
            if (item instanceof BucketItem bucket) {
                Fluid fluid = bucket.content;
                if (fluid != Fluids.EMPTY) {
                    Material bucketTexture = new Material(Identifier.withDefaultNamespace("item/bucket"));
                    Material fluidMask = new Material(
                            Identifier.fromNamespaceAndPath("neoforge", "item/mask/bucket_fluid"));
                    DynamicFluidContainerModel.Textures textures = new DynamicFluidContainerModel.Textures(
                            Optional.of(bucketTexture),
                            Optional.of(bucketTexture),
                            Optional.of(fluidMask),
                            Optional.empty());
                    items.itemModelOutput.accept(item,
                            new DynamicFluidContainerModel.Unbaked(
                                    textures, fluid, fluid.getFluidType().isLighterThanAir(),
                                    false, true, false));
                    continue;
                }
            }
            Identifier texture = textureOf(path);
            if (texture == null) {
                texture = Identifier.fromNamespaceAndPath(ElementumCore.MODID, "item/" + path);
            }
            ModelTemplate template = isHandheld(item)
                    ? ModelTemplates.FLAT_HANDHELD_ITEM
                    : ModelTemplates.FLAT_ITEM;
            items.generateFlatItem(item, texture, template);
        }
    }

    private void cubeWithTexture(BlockModelGenerators blocks, Block block, Identifier texture) {
        TextureMapping mapping = TextureMapping.cube(new Material(texture, false));
        Identifier model = ModelTemplates.CUBE_ALL.create(block, mapping, blocks.modelOutput);
        blocks.blockStateOutput.accept(
                BlockModelGenerators.createSimpleBlock(block, BlockModelGenerators.plainVariant(model)));
    }

    private static String blockPath(Block block) {
        Identifier id = BuiltInRegistries.BLOCK.getKey(block);
        return id == null ? "unknown" : id.getPath();
    }

    private Identifier blockTextureOf(String path) {
        Map<String, String> index = blockTextureIndex();
        String relative = index.get(path);
        if (relative == null && path.endsWith("_block")) {
            relative = index.get(path.substring(0, path.length() - "_block".length()));
        }
        if (relative == null) {
            relative = index.get(path + "_block");
        }
        if (relative == null) {
            return null;
        }
        return Identifier.fromNamespaceAndPath(ElementumCore.MODID, "block/" + relative);
    }

    private Map<String, String> blockTextureIndex() {
        if (blockTextureIndex == null) {
            blockTextureIndex = scanTextures("block", BLOCK_TEXTURE_ROOT);
        }
        return blockTextureIndex;
    }

    private static String itemPath(Item item) {
        Identifier id = BuiltInRegistries.ITEM.getKey(item);
        return id == null ? "unknown" : id.getPath();
    }

    private static boolean isHandheld(Item item) {
        String path = itemPath(item);
        return path.endsWith("_sword")
                || path.endsWith("_pickaxe")
                || path.endsWith("_axe")
                || path.endsWith("_shovel")
                || path.endsWith("_hoe");
    }

    private Identifier textureOf(String itemPath) {
        Map<String, String> index = textureIndex();
        String relative = index.get(itemPath);
        if (relative == null) {
            return null;
        }
        return Identifier.fromNamespaceAndPath(ElementumCore.MODID, "item/" + relative);
    }

    private static Path textureRoot(String kind) {
        Path runDir = Path.of(System.getProperty("user.dir")).toAbsolutePath();
        Path projectRoot = runDir.getFileName() != null && "run".equals(runDir.getFileName().toString())
                ? runDir.getParent()
                : runDir;
        Path candidate = projectRoot.resolve("src/main/resources/assets")
                .resolve(ElementumCore.MODID).resolve("textures").resolve(kind);
        if (Files.isDirectory(candidate)) {
            return candidate;
        }
        try {
            var url = ModModelProvider.class.getClassLoader()
                    .getResource("assets/" + ElementumCore.MODID + "/textures/" + kind);
            if (url != null && "file".equals(url.getProtocol())) {
                return Path.of(url.toURI());
            }
        } catch (Exception ignored) {
        }
        return "block".equals(kind) ? BLOCK_TEXTURE_ROOT : ITEM_TEXTURE_ROOT;
    }

    private Map<String, String> textureIndex() {
        if (textureIndex == null) {
            textureIndex = scanTextures("item", ITEM_TEXTURE_ROOT);
        }
        return textureIndex;
    }

    private static Map<String, String> scanTextures(String kind, Path fallback) {
        Map<String, String> index = new HashMap<>();
        Path root = textureRoot(kind);
        if (Files.isDirectory(root)) {
            try (Stream<Path> stream = Files.walk(root)) {
                stream.filter(Files::isRegularFile)
                        .filter(p -> p.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".png"))
                        .forEach(p -> {
                            String name = p.getFileName().toString();
                            name = name.substring(0, name.length() - 4);
                            String relative = root.relativize(p).toString()
                                    .replace('\\', '/');
                            relative = relative.substring(0, relative.length() - 4);
                            index.putIfAbsent(name, relative);
                        });
            } catch (IOException ignored) {
                // 扫描失败时退回默认路径
            }
        }
        return index;
    }
}
