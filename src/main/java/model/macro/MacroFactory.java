package model.macro;

import java.util.List;

public class MacroFactory {

    public static Macro createAppMacro(String appName) {
        return new Macro(
                "Abrir " + appName,
                List.of("OPEN_APP:" + appName)
        );
    }

    public static Macro createUrlMacro(String url) {
        return new Macro(
                "Abrir URL",
                List.of("OPEN_URL:" + url)
        );
    }
}
