package net.notultron.ultcreatelib;

import net.fabricmc.api.ClientModInitializer;

public class UltronsCreationsLibraryClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        UltronsCreationsLibrary.LOGGER.info("Hello Client!");
    }
}
