package CreationalPattern.SingletonPattern;

class AppConfig {
    private static final AppConfig INSTANCE =
        new AppConfig();

    private String appName = "E-Commerce";
    private String theme = "Light";

    private AppConfig() {
    }

    public static AppConfig getInstance() {
        return INSTANCE;
    }

    public String getAppName() {
        return appName;
    }

    public String getTheme() {
        return theme;
    }

    public void setTheme(String theme) {
        this.theme = theme;
    }
}

public class Main {
    public static void main(String[] args) {
        AppConfig config1 = AppConfig.getInstance();
        AppConfig config2 = AppConfig.getInstance();

        System.out.println(
            "Nama aplikasi: " + config1.getAppName()
        );

        System.out.println(
            "Instance sama: " + (config1 == config2)
        );

        System.out.println(
            "Tema awal: " + config2.getTheme()
        );

        config1.setTheme("Dark");

        System.out.println(
            "Tema config1: " + config1.getTheme()
        );

        System.out.println(
            "Tema config2: " + config2.getTheme()
        );
    }
}