package com.immersivefx.config;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;
import me.shedaniel.autoconfig.annotation.ConfigEntry;
import me.shedaniel.clothconfig2.gui.entries.SelectionListEntry;

import java.util.Locale;

@Config(name = "immersivefx")
public class ImmersiveFXConfig implements ConfigData {

    public boolean enabled = true;

    @ConfigEntry.Gui.Tooltip
    @ConfigEntry.Gui.EnumHandler(option = ConfigEntry.Gui.EnumHandler.EnumDisplayOption.BUTTON)
    public Quality quality = Quality.MEDIUM;

    // ---- Renk tonlaması (tüm seviyeler) ----
    @ConfigEntry.BoundedDiscrete(min = 60, max = 150)
    public int exposure = 104;
    @ConfigEntry.BoundedDiscrete(min = 70, max = 140)
    public int contrast = 108;
    @ConfigEntry.BoundedDiscrete(min = 50, max = 160)
    public int saturation = 118;
    @ConfigEntry.BoundedDiscrete(min = 0, max = 100)
    public int sunsetTint = 60;

    // ---- SSAO (Orta ve üstü) ----
    @ConfigEntry.BoundedDiscrete(min = 0, max = 100)
    public int aoIntensity = 70;
    @ConfigEntry.BoundedDiscrete(min = 20, max = 200)
    public int aoRadius = 80;          // 0.01 blok birimi

    // ---- Işık huzmeleri (Yüksek) ----
    @ConfigEntry.BoundedDiscrete(min = 0, max = 100)
    public int godRayIntensity = 55;

    // ---- Dinamik gölgeler (Yüksek) [ADIM 2] ----
    public boolean shadowsEnabled = true;

    @ConfigEntry.Gui.EnumHandler(option = ConfigEntry.Gui.EnumHandler.EnumDisplayOption.BUTTON)
    public ShadowResolution shadowResolution = ShadowResolution.RES_1024;

    @ConfigEntry.BoundedDiscrete(min = 24, max = 128)
    public int shadowDistance = 48;          // blok
    @ConfigEntry.BoundedDiscrete(min = 1, max = 4)
    public int shadowUpdateInterval = 2;     // kaç karede bir gölge haritası yenilenir
    @ConfigEntry.BoundedDiscrete(min = 0, max = 100)
    public int shadowStrength = 65;

    public static ImmersiveFXConfig get() {
        return AutoConfig.getConfigHolder(ImmersiveFXConfig.class).getConfig();
    }

    @Override
    public void validatePostLoad() {
        if (quality == null) quality = Quality.MEDIUM;
        if (shadowResolution == null) shadowResolution = ShadowResolution.RES_1024;
    }

    public enum Quality implements SelectionListEntry.Translatable {
        LOW, MEDIUM, HIGH;

        @Override
        public String getKey() {
            return "immersivefx.quality." + name().toLowerCase(Locale.ROOT);
        }

        public boolean atLeast(Quality other) {
            return compareTo(other) >= 0;
        }
    }

    public enum ShadowResolution implements SelectionListEntry.Translatable {
        RES_512(512), RES_1024(1024), RES_2048(2048);

        public final int size;

        ShadowResolution(int size) {
            this.size = size;
        }

        @Override
        public String getKey() {
            return "immersivefx.shadowres." + size;
        }
    }
}
