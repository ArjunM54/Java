
class Permissions {

    static final int ENTER = 1;
    static final int LOCK = 2;
    static final int GUEST = 4;
    static final int FREEZE = 8;

    // Grant a permission
    static int grant(int current, int flag) {
        return current | flag;
    }

    // Revoke a permission
    static int revoke(int current, int flag) {
        return current & ~flag;
    }

    // Check whether a permission exists
    static boolean has(int current, int flag) {
        return (current & flag) != 0;
    }

    // Toggle a permission
    static int toggle(int current, int flag) {
        return current ^ flag;
    }

    // Display enabled permissions
    static String describe(int current) {

        String result = "";

        if (has(current, ENTER))
            result += "ENTER|";

        if (has(current, LOCK))
            result += "LOCK|";

        if (has(current, GUEST))
            result += "GUEST|";

        if (has(current, FREEZE))
            result += "FREEZE|";

        if (result.equals(""))
            return "NONE";

        return result.substring(0, result.length() - 1);
    }

    public static void main(String[] args) {

        int current = 0;

        System.out.println("Initial: " + describe(current));

        current = grant(current, ENTER);
        System.out.println("Grant ENTER: " + describe(current));

        current = grant(current, GUEST);
        System.out.println("Grant GUEST: " + describe(current));

        current = toggle(current, LOCK);
        System.out.println("Toggle LOCK: " + describe(current));

        current = revoke(current, ENTER);
        System.out.println("Revoke ENTER: " + describe(current));
    }
}
