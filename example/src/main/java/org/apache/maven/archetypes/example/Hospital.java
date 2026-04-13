package org.apache.maven.archetypes.example;
public class Hospital {

    private int hospitalId;
    private String hospitalName;
    private Doctor doctor;

    public Hospital() {}

    public void setHospitalId(int hospitalId) {
        this.hospitalId = hospitalId;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public String toString() {
        return "Hospital [hospitalId=" + hospitalId + ", hospitalName=" + hospitalName + ", " + doctor + "]";
    }
}
