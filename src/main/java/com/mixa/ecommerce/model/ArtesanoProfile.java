package com.mixa.ecommerce.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name ="ArtesanoProfile")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ArtesanoProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(unique = true, nullable = false)
    private Long idArtesanoProfile;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String artesanoStory;


    @Column(nullable = false)
    private String profilePictureUrl;


    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;


    @ManyToOne
    @JoinColumn(name = "state_id", nullable = false)
    private State state;
}