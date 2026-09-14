package io.github.fishstiz.cursors_extended.services;

public class NeoForgeServiceFactory implements ServiceFactory {
    @Override
    public PlatformHelper createPlatformHelper() {
        return new NeoForgePlatformHelper();
    }

    @Override
    public SDLMouseOpsHandler createSDLMouseOpsHandler() {
        return new SDLMouseOpsHandler() {
        };
    }
}
