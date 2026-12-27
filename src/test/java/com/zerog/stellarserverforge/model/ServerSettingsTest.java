package com.zerog.stellarserverforge.model;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ServerSettingsTest {

    private static String loadCatalogUrl(String savedUrl) throws Exception {
        String json = "{\"zeroGCatalogUrl\":\"" + savedUrl + "\"}";
        return new ObjectMapper().readValue(json, ServerSettings.class).getZeroGCatalogUrl();
    }

    @Test
    void savedPreRenameDefaultCatalogUrlIsMigrated() throws Exception {
        assertEquals(ServerSettings.DEFAULT_ZEROG_CATALOG_URL, loadCatalogUrl(
                "https://raw.githubusercontent.com/ZeroG-Network-PTY-LTD/StellarServerForge/main/zerog-mods-catalog.json"));
    }

    @Test
    void customCatalogUrlIsKept() throws Exception {
        String custom = "https://example.com/my-catalog.json";
        assertEquals(custom, loadCatalogUrl(custom));
    }
}
