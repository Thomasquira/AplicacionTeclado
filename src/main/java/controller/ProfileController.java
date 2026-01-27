package controller;

import model.profile.Profile;
import model.profile.ProfileRepository;

public class ProfileController {

    private final ProfileRepository repository;

    public ProfileController(ProfileRepository repository) {
        this.repository = repository;
    }

    public void save(Profile profile) {
        repository.save(profile);
    }

    public Profile load(String name) {
        return repository.load(name);
    }
}
