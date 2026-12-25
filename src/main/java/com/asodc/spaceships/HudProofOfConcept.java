package com.asodc.spaceships;

import com.jme3.app.SimpleApplication;
import com.jme3.system.AppSettings;
import com.jme3.ui.Picture;

public class HudProofOfConcept extends SimpleApplication {
    public static void main(String... args) {
        AppSettings appSettings = new AppSettings(true);
        // closing a native Wayland window can crash GNOME, so use X11 (only affects Linux)
        appSettings.setX11PlatformPreferred(true);

        HudProofOfConcept app = new HudProofOfConcept();
        app.setSettings(appSettings);
        app.start();
    }

    @Override
    public void simpleInitApp() {
        configureFlyCam();
        initGui();
    }

    private void configureFlyCam() {
        flyCam.setEnabled(false);
    }

    private void initGui() {
        Picture picture = new Picture("pic");
        picture.setImage(assetManager, "Textures/ColoredTex/Monkey.png", true);
        picture.setWidth(settings.getWidth() / 2f);
        picture.setHeight(settings.getHeight() / 2f);
        picture.setPosition(settings.getWidth() / 4f, settings.getHeight() / 4f);

        guiNode.attachChild(picture);
    }
}
