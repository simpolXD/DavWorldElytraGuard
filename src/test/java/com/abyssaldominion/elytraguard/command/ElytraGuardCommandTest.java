package com.abyssaldominion.elytraguard.command;

import com.abyssaldominion.elytraguard.AbyssaldominionWorldElytraGuard;
import com.abyssaldominion.elytraguard.config.ElytraGuardConfig;
import io.papermc.paper.plugin.configuration.PluginMeta;
import net.kyori.adventure.text.Component;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.logging.Logger;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ElytraGuardCommandTest {
    @Test
    void descriptorRegistersOneUngatedRootAndSubcommandPermissions() {
        var descriptor = YamlConfiguration.loadConfiguration(new InputStreamReader(
            getClass().getResourceAsStream("/plugin.yml"), StandardCharsets.UTF_8));
        assertEquals("1.0.1", descriptor.getString("version"));
        assertEquals("AbyssaldominionWorldElytraGuard", descriptor.getString("name"));
        assertFalse(descriptor.contains("commands.elytraguard.permission"));
        assertFalse(descriptor.contains("commands.elytraguard.version"));
        assertEquals("op", descriptor.getString("permissions.elytraguard.reload.default"));
        assertFalse(descriptor.getBoolean("permissions.worldelytraguard.reload.default"));
        assertTrue(descriptor.getBoolean("permissions.elytraguard.version.default"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"elytraguard.reload", "worldelytraguard.reload"})
    void reloadAcceptsDocumentedAndLegacyPermission(String permission) {
        var plugin = mock(AbyssaldominionWorldElytraGuard.class);
        var config = mock(ElytraGuardConfig.class);
        var sender = mock(CommandSender.class);
        when(sender.hasPermission(permission)).thenReturn(true);
        when(plugin.getConfigManager()).thenReturn(config);
        when(config.getMessage("reload-success")).thenReturn("Reloaded");
        when(plugin.getLogger()).thenReturn(Logger.getAnonymousLogger());
        assertTrue(new ElytraGuardCommand(plugin).onCommand(sender, null, "elytraguard", new String[]{"RELOAD"}));
        verify(config).reload();
    }

    @Test
    void unprivilegedRequestsNeverReachConfigEvenRepeatedly() {
        var plugin = mock(AbyssaldominionWorldElytraGuard.class);
        var sender = mock(CommandSender.class);
        var command = new ElytraGuardCommand(plugin);
        for (int i = 0; i < 1000; i++) {
            assertTrue(command.onCommand(sender, null, "elytraguard", new String[]{"reload"}));
        }
        verifyNoInteractions(plugin);
    }

    @Test
    void versionNeedsOnlyItsOwnPermission() {
        var plugin = mock(AbyssaldominionWorldElytraGuard.class);
        var sender = mock(CommandSender.class);
        var command = new ElytraGuardCommand(plugin);
        assertTrue(command.onCommand(sender, null, "elytraguard", new String[]{"version"}));
        verifyNoInteractions(plugin);

        var meta = mock(PluginMeta.class);
        when(plugin.getPluginMeta()).thenReturn(meta);
        when(meta.getVersion()).thenReturn("1.0.1");
        when(sender.hasPermission("elytraguard.version")).thenReturn(true);
        clearInvocations(sender);
        assertTrue(command.onCommand(sender, null, "elytraguard", new String[]{"version"}));
        verify(sender, times(2)).sendMessage(any(Component.class));
        verify(sender, never()).hasPermission("elytraguard.reload");
        verify(sender, never()).hasPermission("worldelytraguard.reload");
    }
}
