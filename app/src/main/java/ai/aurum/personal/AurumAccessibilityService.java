package ai.aurum.personal;

import android.accessibilityservice.AccessibilityService;
import android.view.accessibility.AccessibilityEvent;

/**
 * User-enabled service. A4 has no remote listener or passive event collection.
 * Only the owner's in-app approval flow invokes global navigation actions.
 */
public final class AurumAccessibilityService extends AccessibilityService {
    private static volatile AurumAccessibilityService connected;

    public static boolean isConnected() { return connected != null; }

    public static boolean runGlobalAction(int action) {
        AurumAccessibilityService service = connected;
        return service != null && service.performGlobalAction(action);
    }

    @Override protected void onServiceConnected() {
        super.onServiceConnected();
        connected = this;
    }

    @Override public void onAccessibilityEvent(AccessibilityEvent event) {
        // No automatic data capture.
    }

    @Override public void onInterrupt() {
        // No ongoing automated workflow.
    }

    @Override public void onDestroy() {
        if (connected == this) connected = null;
        super.onDestroy();
    }
}
