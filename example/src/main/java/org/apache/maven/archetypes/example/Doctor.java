package org.apache.maven.archetypes.example;
public class Doctor {

    private int id;
    private String name;
    private String specialization;

    public Doctor() {}

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String toString() {
        return "Doctor [id=" + id + ", name=" + name + ", specialization=" + specialization + "]";
    }
}