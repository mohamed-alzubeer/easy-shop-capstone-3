package org.yearup.controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.yearup.models.Profile;
import org.yearup.models.User;
import org.yearup.service.ProfileService;
import org.yearup.service.UserService;
import java.security.Principal;

@RestController
@RequestMapping("/profile")
@CrossOrigin
@PreAuthorize("isAuthenticated()")
public class ProfileController {
    private final ProfileService profileService;
    private final UserService userService;

    public ProfileController(ProfileService profileService, UserService userService) {
        this.profileService = profileService;
        this.userService = userService;
    }

    //add Get profile method
    //GET http://localhost:8080/profile
    @GetMapping
    public Profile getProfile(Principal principal) {
        //get the currently logged-in username
        String username = principal.getName();
        //find the user by username
        User user = userService.getByUserName(username);
        //get the user ID
        int userId = user.getId();
        //retrieve the user profile
        return profileService.getByUserId(userId);
    }

    // update the currently logged-in user's profile
    @PutMapping
    public Profile updateProfile(
            @RequestBody Profile profile,
            Principal principal) {
        // get the currently logged-in username
        String username = principal.getName();

        // find the user by username
        User user = userService.getByUserName(username);

        // get the user ID
        int userId = user.getId();

        // update the user's profile
        return profileService.update(userId, profile);
    }
}
