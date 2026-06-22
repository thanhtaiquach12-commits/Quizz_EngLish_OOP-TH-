package com.dht.utils.theme;

import javafx.scene.Scene;

public enum themeType {
    DEFAULT {
        @Override
        public void updateThemes(Scene scene) {
            ThemeManager.setThemes(new DefaultFactory());
            ThemeManager.applyThemes(scene);        
        }
    }, DARK {
        @Override
        public void updateThemes(Scene scene) {
            ThemeManager.setThemes(new DarkFactory());
            ThemeManager.applyThemes(scene);
        }
    }, LIGHT {
        @Override
        public void updateThemes(Scene scene) {
            ThemeManager.setThemes(new LightFactory());
            ThemeManager.applyThemes(scene);
        }
    };
    
    public abstract void updateThemes(Scene scene);
}
