/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.io.File;
import model.*;
import view.ProfileButtonView;
import view.ProfileManagerView;

/**
 *
 * @author thomas
 */
public class ProfileController {
    private ProfileManager model;
    private ProfileManagerView view;

    private ProfileButtonView selectedBtn;

    public ProfileController(ProfileManager model, ProfileManagerView view) {
        this.model = model;
        this.view = view;

        loadProfiles();
    }

    private void loadProfiles() {
        File folder = new File("profiles/");
        File[] files = folder.listFiles((d, n) -> n.endsWith(".dat"));

        int y = 10;

        if (files != null) {
            for (File f : files) {
                String name = f.getName().replace(".dat", "");
                Profile profile = model.load(name);

                ProfileButtonView btn = new ProfileButtonView(profile.getName());

                btn.addActionListener(e -> selectProfile(btn, profile));

                view.addProfileButton(btn, y);
                y += 60;
            }
        }
    }

    private void selectProfile(ProfileButtonView btn, Profile profile) {
        if (selectedBtn != null) {
            selectedBtn.setSelected(false);
        }

        selectedBtn = btn;
        selectedBtn.setSelected(true);

        view.clearConfig();
        view.showProfileName(profile.getName());
    }
}
