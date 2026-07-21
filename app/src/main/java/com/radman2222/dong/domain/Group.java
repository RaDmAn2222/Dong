package com.radman2222.dong.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class Group {

    private static int BASE_ID = 0;

    private final int ID;
    private String name;
    private Currency currency;
    private final LocalDate createdDate;
    private final ArrayList<Expense> expenses;
    private final Set<Person> people;
    private String imagePath;

    public Group(String name, Currency currency) {
        this(name, currency, null);
    }

    public Group(String name, Currency currency, String imagePath) {
        this.ID = ++BASE_ID;

        setName(name);
        setCurrency(currency);

        this.createdDate = LocalDate.now();
        this.expenses = new ArrayList<>();
        this.people = new HashSet<>();
        this.imagePath = imagePath;
    }

    /**
     * Reconstructs a Group from the database.
     */
    public Group(
            int id,
            String name,
            Currency currency,
            LocalDate createdDate,
            String imagePath
    ) {

        this.ID = id;

        if (id > BASE_ID) {
            BASE_ID = id;
        }

        setName(name);
        setCurrency(currency);

        this.createdDate = createdDate;
        this.expenses = new ArrayList<>();
        this.people = new HashSet<>();
        this.imagePath = imagePath;
    }

    public int getID() {
        return ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Group name cannot be empty.");
        }

        this.name = name;
    }

    public Currency getCurrency() {
        return currency;
    }

    public void setCurrency(Currency currency) {
        if (currency == null) {
            throw new IllegalArgumentException("Currency cannot be null.");
        }

        this.currency = currency;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public ArrayList<Expense> getExpenses() {
        return new ArrayList<>(expenses);
    }

    public void addExpense(Expense expense) {
        if (expense == null) {
            throw new IllegalArgumentException("Expense cannot be null.");
        }

        expenses.add(expense);
    }

    public Expense addExpense(String title,
                              Person purchaser,
                              Set<Person> participants,
                              Currency currency,
                              BigDecimal amount,
                              LocalDate date,
                              String note) {

        Expense expense = new Expense(
                title,
                purchaser,
                participants,
                amount,
                date,
                note
        );

        expenses.add(expense);
        return expense;
    }

    public void removeExpense(Expense expense) {
        expenses.remove(expense);
    }

    public Set<Person> getPeople() {
        return new HashSet<>(people);
    }

    public Person addPerson(String personName) throws Exception {
        Person person = new Person(personName);
        people.add(person);
        return person;
    }

    public boolean removePerson(Person person) {
        return people.remove(person);
    }

    public Person findPerson(String personName) {
        if (personName == null) {
            return null;
        }

        for (Person person : people) {
            if (person.getName().equals(personName)) {
                return person;
            }
        }

        return null;
    }

    public HashMap<Person, BigDecimal> calculateEachParticipantBalance() {
        HashMap<Person, BigDecimal> balances = new HashMap<>();

        for (Expense expense : expenses) {

            for (Person participant : expense.getParticipants()) {

                BigDecimal share = expense.getShare().negate();

                if (participant.equals(expense.getPurchaser())) {
                    share = share.add(expense.getAmount());
                }

                balances.put(
                        participant,
                        balances.getOrDefault(participant, BigDecimal.ZERO).add(share)
                );
            }
        }

        return balances;
    }

    public ArrayList<Payment> calculatePayments() {

        ArrayList<Payment> payments = new ArrayList<>();

        HashMap<Person, BigDecimal> balances = calculateEachParticipantBalance();

        ArrayList<Person> debtors = new ArrayList<>();
        ArrayList<Person> creditors = new ArrayList<>();

        for (Person person : balances.keySet()) {

            if (balances.get(person).compareTo(BigDecimal.ZERO) < 0) {
                debtors.add(person);
            } else if (balances.get(person).compareTo(BigDecimal.ZERO) > 0) {
                creditors.add(person);
            }
        }

        int i = 0;
        int j = 0;

        while (i < debtors.size() && j < creditors.size()) {

            Person debtor = debtors.get(i);
            Person creditor = creditors.get(j);

            BigDecimal debt = balances.get(debtor).negate();
            BigDecimal credit = balances.get(creditor);

            BigDecimal paymentAmount =
                    debt.min(credit);

            payments.add(
                    new Payment(
                            debtor,
                            creditor,
                            paymentAmount,
                            currency
                    )
            );

            balances.put(
                    debtor,
                    balances.get(debtor).add(paymentAmount)
            );

            balances.put(
                    creditor,
                    balances.get(creditor).subtract(paymentAmount)
            );

            if (balances.get(debtor).compareTo(BigDecimal.ZERO) == 0) {
                i++;
            }

            if (balances.get(creditor).compareTo(BigDecimal.ZERO) == 0) {
                j++;
            }
        }

        return payments;
    }

    public void clear() {
        expenses.clear();
        people.clear();
    }

    @Override
    public String toString() {
        return name;
    }

    public BigDecimal totalExpenses() {
        BigDecimal total = BigDecimal.ZERO;
        for (Expense expense: this.expenses) {
            total = total.add(expense.getAmount());
        }
        return total;
    }

    public Expense findExpense(int expenseID) {
        for (Expense expense : this.expenses) {
            if (expense.getID() == expenseID) {
                return expense;
            }
        }
        return null;
    }

    public void deleteExpense(int expenseID) {
        this.expenses.removeIf(expense -> expense.getID() == expenseID);
    }

    public Person findPerson(int personID) {
        for (Person person : this.people) {
            if (person.getID() == personID) {
                return person;
            }
        }
        return null;
    }

    public void deletePerson(int personID) {
        this.people.removeIf(person -> person.getID() == personID);
    }

    public void addExpenses(java.util.Collection<Expense> expenses) {
        this.expenses.addAll(expenses);
    }

    public void addPeople(java.util.Collection<Person> people) {
        this.people.addAll(people);
    }
}