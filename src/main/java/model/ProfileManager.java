package model;

import java.io.*;

public class ProfileManager {

    private final String folder = "profiles/";

    public ProfileManager() {
        File dir = new File(folder);
        if (!dir.exists()) dir.mkdirs();
    }

    public void save(Profile profile) {
        try (ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream(folder + profile.getName() + ".dat"))) {

            out.writeObject(profile);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Profile load(String name) {
        try (ObjectInputStream in = new ObjectInputStream(
                new FileInputStream(folder + name + ".dat"))) {

            return (Profile) in.readObject();

        } catch (Exception e) {
            return null;
        }
    }
}
