package com.radman2222.dong.domain;

public class Person {

    private static int BASE_ID = 0;

    private final int ID;
    private String name;

    /**
     * Creates a new person.
     * A new ID is generated automatically.
     */
    public Person(String name) {
        this.ID = ++BASE_ID;
        setName(name);
    }

    /**
     * Reconstructs a person from the database.
     */
    public Person(int id, String name) {
        this.ID = id;
        setName(name);

        // Keep BASE_ID ahead of loaded IDs
        if (id > BASE_ID) {
            BASE_ID = id;
        }
    }

    public int getID() {
        return ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }

        this.name = name;
    }

    @Override
    public String toString() {
        return name + " | (ID: " + ID + ")";
    }
}