class Config {
    static String appName;

    static {
        appName = "My Java App";
        System.out.println("Static block executed");
    }
}

public class configurationfile{
    public static void main(String[] args) {
        System.out.println(Config.appName);
    }
}