package model;

public class Team {

    private int id;
    private String specialty;
    private int consultantId;

    public Team() {}

    public Team(String specialty, int consultantId) {
        this.specialty = specialty;
        this.consultantId = consultantId;
    }

    // getters & setters
}