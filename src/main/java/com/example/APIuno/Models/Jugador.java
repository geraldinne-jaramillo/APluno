package com.example.APIuno.Models;

public class Jugador {

    private Integer id;
    private Integer hoursPlayed;
    private String classification;
    private String descripction;
    private String profilePhoto;

    public Jugador() {
    }

    public Jugador(Integer id, Integer hoursPlayed, String classification, String descripction, String profilePhoto) {
        this.id = id;
        this.hoursPlayed = hoursPlayed;
        this.classification = classification;
        this.descripction = descripction;
        this.profilePhoto = profilePhoto;
    }

    //getter
    public Integer getId() {
        return id;
    }

    public Integer getHoursPlayed() {
        return hoursPlayed;
    }

    public String getClassification() {
        return classification;
    }

    public String getDescripction() {
        return descripction;
    }

    public String getProfilePhoto() {
        return profilePhoto;
    }

    //Setter
    public void setId(Integer id) {
        this.id = id;
    }

    public void setHoursPlayed(Integer hoursPlayed) {
        this.hoursPlayed = hoursPlayed;
    }

    public void setClassification(String classification) {
        this.classification = classification;
    }

    public void setDescripction(String descripction) {
        this.descripction = descripction;
    }

    public void setProfilePhoto(String profilePhoto) {
        this.profilePhoto = profilePhoto;
    }
}
