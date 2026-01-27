/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 *
 * @author thomas
 */
public class ProfileRepository {
    private static final String FOLDER = "profiles/";

    public ProfileRepository() {
        File dir = new File(FOLDER);
        if (!dir.exists()) dir.mkdirs();
    }

    public void save(Profile profile) {
        try (ObjectOutputStream out =
                     new ObjectOutputStream(
                             new FileOutputStream(FOLDER + profile.getName() + ".dat"))) {
            out.writeObject(profile);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Profile load(String name) {
        try (ObjectInputStream in =
                     new ObjectInputStream(
                             new FileInputStream(FOLDER + name + ".dat"))) {
            return (Profile) in.readObject();
        } catch (Exception e) {
            return null;
        }
    }
}
