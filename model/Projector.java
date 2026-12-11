package model;

/** INHERITANCE: specialised equipment with a 1-day loan limit. */
public class Projector extends Equipment {
    @Override public int getMaxLoanDays() { return 1; }
}
