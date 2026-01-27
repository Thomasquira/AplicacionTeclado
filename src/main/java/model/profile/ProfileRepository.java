package model.profile;

import java.io.*;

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
