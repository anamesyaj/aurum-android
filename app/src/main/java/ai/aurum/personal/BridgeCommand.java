package ai.aurum.personal;

import java.util.Locale;

/** Parse untrusted text into a small allowlist of local device actions. */
public final class BridgeCommand {
    public enum Type { HOME, BACK, RECENTS, NOTIFICATIONS, QUICK_SETTINGS, SETTINGS, OPEN_APP }
    public final Type type;
    public final String argument;

    private BridgeCommand(Type type, String argument) {
        this.type = type;
        this.argument = argument;
    }

    public static BridgeCommand parse(String input) {
        if (input == null || input.length() > 256) return null;
        String trimmed = input.trim();
        if (!trimmed.regionMatches(true, 0, "AURUM:", 0, 6)) return null;
        String value = trimmed.substring(6);
        String keyword = value.toUpperCase(Locale.ROOT);
        switch (keyword) {
            case "HOME": return new BridgeCommand(Type.HOME, "");
            case "BACK": return new BridgeCommand(Type.BACK, "");
            case "RECENTS": return new BridgeCommand(Type.RECENTS, "");
            case "NOTIFICATIONS": return new BridgeCommand(Type.NOTIFICATIONS, "");
            case "QUICK_SETTINGS": return new BridgeCommand(Type.QUICK_SETTINGS, "");
            case "SETTINGS": return new BridgeCommand(Type.SETTINGS, "");
            default:
                if (keyword.startsWith("OPEN_APP:")) {
                    String packageName = value.substring("OPEN_APP:".length());
                    if (packageName.length() > 180 || !packageName.matches(
                            "[A-Za-z_][A-Za-z0-9_]*(\\.[A-Za-z_][A-Za-z0-9_]*)+")) {
                        return null;
                    }
                    return new BridgeCommand(Type.OPEN_APP, packageName);
                }
                return null;
        }
    }

    public String description() {
        switch (type) {
            case HOME: return "Go to the Android home screen";
            case BACK: return "Perform Android Back";
            case RECENTS: return "Show recent apps";
            case NOTIFICATIONS: return "Open the notification shade";
            case QUICK_SETTINGS: return "Open quick settings";
            case SETTINGS: return "Open Android Settings";
            case OPEN_APP: return "Launch installed app: " + argument;
            default: throw new IllegalStateException("Unknown bridge action");
        }
    }
}
