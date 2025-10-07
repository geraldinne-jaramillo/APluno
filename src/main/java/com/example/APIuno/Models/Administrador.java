package com.example.APIuno.Models;

public class Administrador {

    private Integer id;
    private String post;
    private Integer experienceTime;
    private String specialty;

    public Administrador() {
    }

    public Administrador(Integer id, String post, Integer experienceTime, String specialty) {
        this.id = id;
        this.post = post;
        this.experienceTime = experienceTime;
        this.specialty = specialty;
    }

    //Getter
    public Integer getId() {
        return id;
    }

    public String getPost() {
        return post;
    }

    public Integer getExperienceTime() {
        return experienceTime;
    }

    public String getSpecialty() {
        return specialty;
    }

    //setter
    public void setId(Integer id) {
        this.id = id;
    }

    public void setPost(String post) {
        this.post = post;
    }

    public void setExperienceTime(Integer experienceTime) {
        this.experienceTime = experienceTime;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }
}
