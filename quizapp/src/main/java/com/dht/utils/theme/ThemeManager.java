package com.dht.utils.theme;

import javafx.scene.Scene;

public class ThemeManager {
    private static ThemeAbstractFactory themes = new DefaultFactory();

    public static void setThemes(ThemeAbstractFactory aThemes) {
        themes = aThemes;
    }
   
    public static void applyThemes(Scene scene){
        scene.getRoot().getStylesheets().clear();
        scene.getRoot().getStylesheets().add(themes.getStyleSheet());
    }
}
