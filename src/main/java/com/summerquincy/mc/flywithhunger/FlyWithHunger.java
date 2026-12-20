package com.summerquincy.mc.flywithhunger;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.NeoForgeMod;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.common.NeoForge;

@Mod(FlyWithHunger.MODID)
public class FlyWithHunger {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "flywithhunger";
    // Directly reference a slf4j logger
//    public static final Logger LOGGER = LogUtils.getLogger();

    private static final ResourceLocation FLIGHT_ATTRIBUTE_MODIFIER = ResourceLocation.fromNamespaceAndPath(MODID, "hungry_flight");

    @SuppressWarnings("unused")
    public FlyWithHunger(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        NeoForge.EVENT_BUS.addListener(EventPriority.LOW, FlyWithHunger::onPlayerTick);
        modContainer.registerConfig(ModConfig.Type.SERVER, Config.CONFIG_SPEC);
    }

    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        AttributeInstance flightAttribute = player.getAttribute(NeoForgeMod.CREATIVE_FLIGHT);
        if (!player.level().isClientSide &&
                !player.isCreative() &&
                !player.isSpectator() &&
                player.getAbilities().flying) {
            Vec3 velocity = player.getKnownMovement();
            int hoverConsumptionInterval = Config.HOVER_CONSUMPTION.getAsInt();
            int horizontalConsumption = Config.HORIZONTAL_CONSUMPTION.getAsInt();
            int verticalConsumption = Config.VERTICAL_CONSUMPTION.getAsInt();
            if (velocity.length() < 1e-5 && hoverConsumptionInterval > 0) { //悬浮状态
                player.causeFoodExhaustion(0.2f / hoverConsumptionInterval);
            } else {
                double horizontalV = Math.sqrt(velocity.x * velocity.x + velocity.z * velocity.z); //水平速度
                double verticalV = Math.abs(velocity.y); //竖直速度
                if (horizontalV > 1e-5 && horizontalConsumption > 0) {
                    player.causeFoodExhaustion((float) horizontalV / horizontalConsumption * 4.0f);
                }
                if (verticalV > 1e-5 && verticalConsumption > 0) {
                    player.causeFoodExhaustion((float) verticalV / verticalConsumption * 4.0f);
                }
            }
        }
        if (flightAttribute != null) {
            boolean disableHungryFlight = Config.DISABLE_HUNGRY_FLIGHT.getAsBoolean();
            if (player.getFoodData().getFoodLevel() == 0 && disableHungryFlight) {
                if (flightAttribute.getValue() > 0) {
                    flightAttribute.addTransientModifier(new AttributeModifier(FLIGHT_ATTRIBUTE_MODIFIER,
                            -1, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
                }
            } else {
                flightAttribute.removeModifier(FLIGHT_ATTRIBUTE_MODIFIER);
            }
        }
    }
}
