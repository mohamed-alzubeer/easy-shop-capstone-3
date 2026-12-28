package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.Profile;
import org.yearup.repository.ProfileRepository;

@Service
public class ProfileService
{
    private final ProfileRepository profileRepository;

    public ProfileService(ProfileRepository profileRepository)
    {
        this.profileRepository = profileRepository;
    }

    public Profile create(Profile profile)
    {
        return profileRepository.save(profile);
    }

    //get a profile by iser ID
    public Profile getByUserId(int userId){
        return  profileRepository.findById(userId).orElse(null);
    }

    //update an existing profile

    public Profile update(int userId, Profile profile)
    {
        //Finds the existing profile
        Profile existingProfile = profileRepository.findById(userId).orElseThrow();
        //updates its information
        existingProfile.setFirstName(profile.getFirstName());
        existingProfile.setLastName(profile.getLastName());
        existingProfile.setPhone(profile.getPhone());
        existingProfile.setEmail(profile.getEmail());
        existingProfile.setAddress(profile.getAddress());
        existingProfile.setCity(profile.getCity());
        existingProfile.setState(profile.getState());
        existingProfile.setZip(profile.getZip());
        //saves the changes to the database.
        return profileRepository.save(existingProfile);
    }
}
