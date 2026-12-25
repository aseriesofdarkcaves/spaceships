package com.asodc.spaceships;

import com.jme3.app.SimpleApplication;
import com.jme3.system.AppSettings;

public class NiftyGuiProofOfConcept extends SimpleApplication {
    @Override
    public void simpleInitApp() {

    }

    public static void main(String... args) {
        AppSettings appSettings = new AppSettings(true);
        // closing a native Wayland window can crash GNOME, so use X11 (only affects Linux)
        appSettings.setX11PlatformPreferred(true);

        NiftyGuiProofOfConcept app = new NiftyGuiProofOfConcept();
        app.setSettings(appSettings);
        app.start();
    }
}
