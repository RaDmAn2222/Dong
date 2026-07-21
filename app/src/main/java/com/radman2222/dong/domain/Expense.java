package com.radman2222.dong.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class Expense {

    private static int BASE_ID = 0;

    private final int ID;
    private String title;
    private Person purchaser;
    private Set<Person> participants;
    private BigDecimal amount;
    private LocalDate date;
    private String note;

    /**
     * Creates a new expense.
     * Generates a new ID.
     */
    public Expense(
            String title,
            Person purchaser,
            Set<Person> participants,
            BigDecimal amount,
            LocalDate date,
            String note
    ) {

        this.ID = ++BASE_ID;

        setTitle(title);
        setPurchaser(purchaser);
        setParticipants(participants);
        setAmount(amount);
        setDate(date);

        this.note = note;
    }

    /**
     * Reconstructs an expense from the database.
     */
    public Expense(
            int id,
            String title,
            Person purchaser,
            Set<Person> participants,
            BigDecimal amount,
            LocalDate date,
            String note
    ) {

        this.ID = id;

        if (id > BASE_ID) {
            BASE_ID = id;
        }

        setTitle(title);
        setPurchaser(purchaser);
        setParticipants(participants);
        setAmount(amount);
        setDate(date);

        this.note = note;
    }

    public int getID() {
        return ID;
    }

    public String getTitle() {
        return title;
    }

    public Person getPurchaser() {
        return purchaser;
    }

    public Set<Person> getParticipants() {
        return new HashSet<>(participants);
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getNote() {
        return note;
    }

    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }

        this.title = title;
    }

    public void setPurchaser(Person purchaser) {
        if (purchaser == null) {
            throw new IllegalArgumentException("Purchaser cannot be null.");
        }

        this.purchaser = purchaser;
    }

    public void setParticipants(Set<Person> participants) {
        if (participants == null) {
            throw new IllegalArgumentException("Participants cannot be null.");
        }

        if (participants.isEmpty()) {
            throw new IllegalArgumentException("Expense must have at least one participant.");
        }

        for (Person participant : participants) {
            if (participant == null) {
                throw new IllegalArgumentException("Participant cannot be null.");
            }
        }

        this.participants = new HashSet<>(participants);
    }

    public void addParticipant(Person participant) {
        if (participant == null) {
            throw new IllegalArgumentException("Participant cannot be null.");
        }

        participants.add(participant);
    }

    public void deleteParticipant(Person participant) {
        participants.remove(participant);
    }

    public void setAmount(BigDecimal amount) {
        if (amount == null) {
            throw new IllegalArgumentException("Amount cannot be null.");
        }

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }

        this.amount = amount;
    }

    public void setDate(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("Date cannot be null.");
        }

        this.date = date;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public BigDecimal getShare() {
        return amount.divide(
                BigDecimal.valueOf(participants.size()),
                RoundingMode.HALF_UP
        );
    }

    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();

        sb.append("Expense #").append(ID)
                .append("\nTitle: ").append(title)
                .append("\nPurchaser: ").append(purchaser)
                .append("\nParticipants:");

        for (Person participant : participants) {
            sb.append("\n  - ").append(participant);
        }

        sb.append("\nAmount: ")
                .append(amount)
                .append("\nDate: ")
                .append(date);

        if (note != null && !note.isBlank()) {
            sb.append("\nNote: ").append(note);
        }

        return sb.toString();
    }
}