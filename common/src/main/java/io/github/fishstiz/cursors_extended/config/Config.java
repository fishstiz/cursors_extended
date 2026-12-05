package io.github.fishstiz.cursors_extended.config;

import io.github.fishstiz.cursors_extended.CursorsExtended;
import io.github.fishstiz.cursors_extended.cursor.Cursor;
import io.github.fishstiz.cursors_extended.services.PlatformHelper;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.io.Serializable;
import java.util.Map;

import static io.github.fishstiz.cursors_extended.util.SettingsUtil.*;

public class Config {
    private String _hash;
    private boolean itemSlotEnabled = true;
    private boolean itemGrabbingEnabled = true;
    private boolean pointerScrollbarEnabled = true;
    private boolean resizeScrollbarEnabled = true;
    private boolean heldCursorsEnabled = true;
    private boolean aggressiveCursor = false;
    private boolean virtualMode = false;
    private boolean nativeAnimatedCursors = true;
    private boolean legacyMode = true;
    private boolean showHotspotGuide = true;
    private boolean resetOnResourceChange = true;
    private boolean remapStandardCursors = true;
    private boolean workarounds = true;
    private final GlobalSettings global = new GlobalSettings();
    private final Object2ObjectOpenHashMap<String, CursorSettings> cursors = new Object2ObjectOpenHashMap<>();
    private transient Map<String, CursorSettings> unknownCursors;
    private transient boolean workaroundsApplicable = true;
    private transient Config initialValues;

    public Config() {
    }

    public static Config defaults() {
        Config config = new Config();
        config.initialValues = new Config();
        return new Config();
    }

    public CursorSettings getOrCreateSettings(Cursor cursor) {
        if (cursor.isCustom()) {
            if (unknownCursors == null) unknownCursors = new Object2ObjectOpenHashMap<>();
            return unknownCursors.computeIfAbsent(cursor.name(), k -> {
                CursorsExtended.LOGGER.error("[cursors_extended] Settings created for custom external cursor '{}'. This should not happen!", k);
                return new CursorSettings();
            });
        }
        return cursors.computeIfAbsent(cursor.name(), k -> new CursorSettings());
    }

    public boolean hasSettings(Cursor cursor) {
        return cursors.containsKey(cursor.name());
    }

    public @Nullable String getHash() {
        return _hash;
    }

    public void setHash(String hash) {
        _hash = hash;
    }

    public boolean hasResourcePack() {
        String hash = _hash;
        return hash != null && !hash.isEmpty();
    }

    public static Config load() {
        Config config = JsonLoader.loadOrDefault(
                Config.class,
                PlatformHelper.INSTANCE.getConfigDir().resolve(CursorsExtended.MOD_ID),
                Config::defaults
        );

        config.initialValues = new Config();
        config.initialValues.itemSlotEnabled = config.itemSlotEnabled;
        config.initialValues.itemGrabbingEnabled = config.itemGrabbingEnabled;
        config.initialValues.pointerScrollbarEnabled = config.pointerScrollbarEnabled;
        config.initialValues.resizeScrollbarEnabled = config.resizeScrollbarEnabled;
        config.initialValues.heldCursorsEnabled = config.heldCursorsEnabled;
        config.initialValues.aggressiveCursor = config.aggressiveCursor;
        config.initialValues.virtualMode = config.virtualMode;
        config.initialValues.nativeAnimatedCursors = config.nativeAnimatedCursors;
        config.initialValues.legacyMode = config.legacyMode;
        config.initialValues.showHotspotGuide = config.showHotspotGuide;
        config.initialValues.remapStandardCursors = config.remapStandardCursors;
        config.initialValues.workarounds = config.workarounds;

        return config;
    }

    public void save() {
        JsonLoader.save(PlatformHelper.INSTANCE.getConfigDir().resolve(CursorsExtended.MOD_ID + ".json"), this);
    }

    public GlobalSettings getGlobal() {
        return global;
    }

    public boolean isItemSlotEnabled() {
        return itemSlotEnabled;
    }

    public void setItemSlotEnabled(boolean itemSlotEnabled) {
        this.itemSlotEnabled = itemSlotEnabled;
    }

    public boolean isItemGrabbingEnabled() {
        return itemGrabbingEnabled;
    }

    public void setItemGrabbingEnabled(boolean itemGrabbingEnabled) {
        this.itemGrabbingEnabled = itemGrabbingEnabled;
    }

    public boolean isAggressiveCursor() {
        return aggressiveCursor;
    }

    public void setAggressiveCursor(boolean aggressiveCursor) {
        this.aggressiveCursor = aggressiveCursor;
    }

    public boolean isVirtualMode() {
        return virtualMode;
    }

    public void setVirtualMode(boolean virtualMode) {
        this.virtualMode = virtualMode;
    }

    public boolean shouldAnimateCursorsNatively() {
        return this.nativeAnimatedCursors;
    }

    public void setNativeAnimatedCursors(boolean nativeAnimatedCursors) {
        this.nativeAnimatedCursors = nativeAnimatedCursors;
    }

    public boolean isLegacyMode() {
        return legacyMode;
    }

    public void setLegacyMode(boolean legacyMode) {
        this.legacyMode = legacyMode;
    }

    public boolean isHeldCursorsEnabled() {
        return heldCursorsEnabled;
    }

    public void setHeldCursorsEnabled(boolean heldCursorsEnabled) {
        this.heldCursorsEnabled = heldCursorsEnabled;
    }

    public boolean isPointerScrollbarEnabled() {
        return pointerScrollbarEnabled;
    }

    public void setPointerScrollbarEnabled(boolean pointerScrollbarEnabled) {
        this.pointerScrollbarEnabled = pointerScrollbarEnabled;
    }

    public boolean isResizeScrollbarEnabled() {
        return resizeScrollbarEnabled;
    }

    public void setResizeScrollbarEnabled(boolean resizeScrollbarEnabled) {
        this.resizeScrollbarEnabled = resizeScrollbarEnabled;
    }

    public boolean isShowHotspotGuide() {
        return showHotspotGuide;
    }

    public void setShowHotspotGuide(boolean showHotspotGuide) {
        this.showHotspotGuide = showHotspotGuide;
    }

    public boolean shouldResetOnResourceChange() {
        return resetOnResourceChange;
    }

    public void setResetOnResourceChange(boolean resetOnResourceChange) {
        this.resetOnResourceChange = resetOnResourceChange;
    }

    public boolean isRemapStandardCursors() {
        return workarounds && remapStandardCursors;
    }

    public void setRemapStandardCursors(boolean remapStandardCursors) {
        this.remapStandardCursors = remapStandardCursors;
    }

    public boolean isWorkaroundsEnabled() {
        return workarounds;
    }

    public void setWorkarounds(boolean workarounds) {
        this.workarounds = workarounds;
    }

    public boolean isWorkaroundsApplicable() {
        return workaroundsApplicable;
    }

    public void setWorkaroundsApplicable(boolean workaroundsApplicable) {
        this.workaroundsApplicable = workaroundsApplicable;
    }

    public boolean isRestartRequiredToApply() {
        return initialValues.workarounds != workarounds;
    }

    public static class CursorSettings extends AbstractCursorSettings implements Serializable {
        protected boolean enabled = ENABLED;
        protected Boolean animated = ANIMATED;

        public void setScale(float scale) {
            this.scale = sanitizeScale(scale);
        }

        public void setXHot(@NonNull Cursor cursor, int xhot) {
            this.xhot = sanitizeXHot(xhot, cursor);
        }

        public void setYHot(@NonNull Cursor cursor, int yhot) {
            this.yhot = sanitizeYHot(yhot, cursor);
        }

        public void setEnabled(boolean enabled) {
            this.enabled = enabled;
        }

        public boolean enabled() {
            return enabled;
        }

        public Boolean animated() {
            return this.animated;
        }

        public void setAnimated(Boolean animated) {
            this.animated = animated;
        }

        private void mergeCommon(CursorProperties metadata) {
            this.scale = sanitizeScale(metadata.scale());
            this.xhot = sanitizeHotspot(metadata.xhot(), Integer.MAX_VALUE);
            this.yhot = sanitizeHotspot(metadata.yhot(), Integer.MAX_VALUE);
            this.animated = metadata.animated();
        }

        public void mergeSelective(CursorProperties metadata) {
            // pack settings should not enable the cursor back on. https://github.com/fishstiz/minecraft-cursor/issues/29
            if (this.enabled) this.enabled = metadata.enabled();
            mergeCommon(metadata);
        }

        public void mergeAll(CursorProperties metadata) {
            this.enabled = metadata.enabled();
            mergeCommon(metadata);
        }

        public CursorSettings copy() {
            CursorSettings settings = new CursorSettings();
            settings.scale = this.scale;
            settings.xhot = this.xhot;
            settings.yhot = this.yhot;
            settings.enabled = this.enabled;
            settings.animated = this.animated;
            return settings;
        }
    }

    public static class GlobalSettings extends AbstractCursorSettings implements Serializable {
        private boolean scaleActive = false;
        private boolean xhotActive = false;
        private boolean yhotActive = false;

        private GlobalSettings() {
        }

        public void setActiveAll(boolean active) {
            setScaleActive(active);
            setXHotActive(active);
            setYHotActive(active);
        }

        public boolean isScaleActive() {
            return scaleActive;
        }

        public void setScaleActive(boolean scaleEnabled) {
            this.scaleActive = scaleEnabled;
        }

        public boolean isXHotActive() {
            return xhotActive;
        }

        public void setXHotActive(boolean xhotActive) {
            this.xhotActive = xhotActive;
        }

        public boolean isYHotActive() {
            return yhotActive;
        }

        public void setYHotActive(boolean yhotActive) {
            this.yhotActive = yhotActive;
        }

        public void setScale(float scale) {
            this.scale = sanitizeScale(scale);
        }

        public void setXHot(double xhot) {
            setXHot((int) xhot);
        }

        public void setXHot(int xhot) {
            this.xhot = Math.max(0, xhot);
        }

        @Override
        public int xhot() {
            return Math.max(0, this.xhot);
        }

        public void setYHot(double yhot) {
            setYHot((int) yhot);
        }

        public void setYHot(int yhot) {
            this.yhot = Math.max(0, yhot);
        }

        @Override
        public int yhot() {
            return Math.max(0, this.yhot);
        }

        @Override
        public boolean enabled() {
            throw new UnsupportedOperationException("GlobalSettings does not have an enabled setting");
        }

        @Override
        public Boolean animated() {
            throw new UnsupportedOperationException("GlobalSettings does not have an animated setting");
        }

        public CursorSettings apply(CursorSettings settings) {
            CursorSettings copied = settings.copy();
            copied.scale = this.isScaleActive() ? this.scale() : copied.scale();
            copied.xhot = this.isXHotActive() ? this.xhot() : copied.xhot();
            copied.yhot = this.isYHotActive() ? this.yhot() : copied.yhot();
            return copied;
        }
    }

    public abstract static class AbstractCursorSettings implements CursorProperties {
        protected float scale = SCALE;
        protected int xhot = X_HOT;
        protected int yhot = Y_HOT;

        public float scale() {
            return scale;
        }

        public int xhot() {
            return xhot;
        }

        public int yhot() {
            return yhot;
        }
    }
}
