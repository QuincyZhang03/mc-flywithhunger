package com.summerquincy.mc.flywithhunger;

import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {
    public static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
    public static final ModConfigSpec.IntValue HOVER_CONSUMPTION =
            BUILDER.comment("How many seconds does it take to consume 1 saturation when hovering?",
                            "Disabled when set to 0",
                            "Range: >=0",
                            "Default: 60")
                    .defineInRange("hoverConsumptionInterval", 60, 0, Integer.MAX_VALUE);
    public static final ModConfigSpec.IntValue HORIZONTAL_CONSUMPTION =
            BUILDER.comment("", "How many meters can a player fly horizontally before 1 saturation is consumed?",
                            "(For reference: sprinting on the ground consumes 1 saturation every 40 meters.)",
                            "Disabled when set to 0")
                    .defineInRange("horizontalFlightConsumption", 120, 0, Integer.MAX_VALUE);
    public static final ModConfigSpec.IntValue VERTICAL_CONSUMPTION =
            BUILDER.comment("", "How many meters can a player fly up or down before 1 saturation is consumed?",
                            "Disabled when set to 0")
                    .defineInRange("verticalFlightConsumption", 50, 0, Integer.MAX_VALUE);
    public static final ModConfigSpec.BooleanValue DISABLE_HUNGRY_FLIGHT =
            BUILDER.comment("", "What happens if a player runs out of his hunger value？",
                            "If set to true, he immediately loses his ability to fly (may cause fall damage or death!),",
                            "Default: false")
                    .define("disableHungryFlight", false);
    public static final ModConfigSpec CONFIG_SPEC = BUILDER.build();

}
