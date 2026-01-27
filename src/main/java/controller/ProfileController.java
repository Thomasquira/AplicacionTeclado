/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import model.*;

/**
 *
 * @author thomas
 */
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
