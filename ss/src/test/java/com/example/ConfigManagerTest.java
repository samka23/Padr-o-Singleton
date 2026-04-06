package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ConfigManagerTest {

    @Test
    public void testSingletonInstance() {
        ConfigManager instance1 = ConfigManager.getInstance();
        ConfigManager instance2 = ConfigManager.getInstance();

        assertSame(instance1, instance2);
    }

    @Test
    public void testConfigMethod() {
        ConfigManager config = ConfigManager.getInstance();
        String result = config.getConfig("teste");

        assertEquals("Valor da chave: teste", result);
    }
}
