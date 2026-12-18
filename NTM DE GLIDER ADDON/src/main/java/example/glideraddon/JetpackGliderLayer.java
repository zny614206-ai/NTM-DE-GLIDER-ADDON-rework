package example.glideraddon;

import com.hbm.handler.ArmorModHandler;
import com.hbm.render.loader.HFRWavefrontObject;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.world.item.ItemStack;

import java.io.IOException;
import java.io.InputStream;

public class JetpackGliderLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {

    private static final ResourceLocation JETPACK_OBJ = ResourceLocation.fromNamespaceAndPath(
            GliderAddon.MODID, "models/armor/jetpack.obj");
    private static final ResourceLocation JETPACK_TEX = ResourceLocation.fromNamespaceAndPath(
            GliderAddon.MODID, "textures/armor/jetpack.png");

    private static HFRWavefrontObject model;

    public JetpackGliderLayer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> renderer) {
        super(renderer);
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight,
                       AbstractClientPlayer player, float limbSwing, float limbSwingAmount,
                       float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        ItemStack chest = player.getInventory().getArmor(2);
        if (chest.isEmpty()) return;

        ItemStack[] mods = ArmorModHandler.pryMods(chest);
        if (mods == null || mods.length <= 1) return;

        ItemStack mod = mods[1];
        if (!(mod.getItem() instanceof JetpackGliderItem)) return;

        if (model == null) {
            try {
                Resource resource = Minecraft.getInstance().getResourceManager()
                        .getResource(JETPACK_OBJ)
                        .orElseThrow();
                try (InputStream stream = resource.open()) {
                    model = new HFRWavefrontObject(JETPACK_OBJ.toString(), stream);
                }
            } catch (IOException e) {
                throw new RuntimeException("Failed to load jetpack OBJ", e);
            }
        }

        boolean wingsOpen = JetpackGliderItem.areWingsOpen(mod);
        int flightMode = JetpackGliderItem.getFlightMode(mod);

        poseStack.pushPose();
        this.getParentModel().body.translateAndRotate(poseStack);
        poseStack.translate(0.0D, 0.25D, 0.16D);
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));

        if (flightMode == 1) {
            poseStack.mulPose(Axis.XP.rotationDegrees(-15.0F));
        } else {
            poseStack.mulPose(Axis.XP.rotationDegrees(0.0F));
        }

        if (wingsOpen) {
            float swing = (float) Math.sin(ageInTicks * 0.6F) * 0.15F;
            poseStack.mulPose(Axis.XP.rotationDegrees(swing * 40.0F));
            poseStack.scale(0.55F, 0.55F, 0.55F);
        } else {
            poseStack.scale(0.45F, 0.45F, 0.45F);
        }

        VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(JETPACK_TEX));
        model.render(poseStack.last(), consumer, packedLight, -1, OverlayTexture.NO_OVERLAY);
        poseStack.popPose();
    }
}