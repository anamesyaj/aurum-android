package ai.aurum.personal;

import org.junit.Test;
import static org.junit.Assert.*;

public final class BridgeCommandTest {
    @Test public void recognizesLocalNavigation() {
        assertEquals(BridgeCommand.Type.HOME, BridgeCommand.parse("AURUM:HOME").type);
        assertEquals(BridgeCommand.Type.BACK, BridgeCommand.parse("aurum:back").type);
        assertEquals(BridgeCommand.Type.QUICK_SETTINGS,
                BridgeCommand.parse("AURUM:QUICK_SETTINGS").type);
    }

    @Test public void recognizesPackageLaunch() {
        BridgeCommand cmd = BridgeCommand.parse("AURUM:OPEN_APP:com.google.android.youtube");
        assertNotNull(cmd);
        assertEquals(BridgeCommand.Type.OPEN_APP, cmd.type);
        assertEquals("com.google.android.youtube", cmd.argument);
    }

    @Test public void rejectsUntrustedOrUnknownCommands() {
        assertNull(BridgeCommand.parse(null));
        assertNull(BridgeCommand.parse("Please delete my files"));
        assertNull(BridgeCommand.parse("AURUM:RUN_SHELL:rm -rf /"));
        assertNull(BridgeCommand.parse("AURUM:OPEN_APP:https://example.com"));
        assertNull(BridgeCommand.parse("AURUM:OPEN_APP:com.app;cmd"));
        assertNull(BridgeCommand.parse("AURUM:OPEN_APP:"));
        assertNull(BridgeCommand.parse("AURUM:HOME\nAURUM:BACK"));
    }
}
