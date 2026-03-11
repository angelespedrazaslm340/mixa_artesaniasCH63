package com.mixa.ecommerce.service;

import com.mixa.ecommerce.model.ArtesanoProfile;
import com.mixa.ecommerce.repository.ArtesanoProfileRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ArtesanoProfileService {
    private final ArtesanoProfileRepository artesanoProfileRepository;

    public List<ArtesanoProfile> getAllProfiles() { return artesanoProfileRepository.findAll(); }
    public ArtesanoProfile getProfileById(Long id) { return artesanoProfileRepository.findById(id).orElse(null); }
    public ArtesanoProfile addProfile(ArtesanoProfile profile) { return artesanoProfileRepository.save(profile); }
    public ArtesanoProfile updateProfile(Long id, ArtesanoProfile profile) {
        ArtesanoProfile existing = artesanoProfileRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setArtesanoStory(profile.getArtesanoStory());
            existing.setProfilePictureUrl(profile.getProfilePictureUrl());
            existing.setUser(profile.getUser());
            existing.setState(profile.getState());
            return artesanoProfileRepository.save(existing);
        }
        return null;
    }
    public void deleteProfile(Long id) { artesanoProfileRepository.deleteById(id); }
}