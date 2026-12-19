class Configuration {

    static String appName;
    static String version;
    static int maxUsers;

    static {
        appName = "My Application";
        version = "1.0";
        maxUsers = 100;

        System.out.println("Configuration Loaded");
    }

    static void display() {
        System.out.println("App Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Users: " + maxUsers);
    }

    static void checkVersion(String v) {
        if (version.equals(v)) {
            System.out.println("Version Supported");
        } else {
            System.out.println("Version Not Supported");
        }
    }
}

public class Applicationconfigure {
    public static void main(String[] args) {

        Configuration.display();

        Configuration.checkVersion("1.0");
        Configuration.checkVersion("2.0");
    }
}