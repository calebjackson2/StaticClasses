package com.pluralsight;

public class NameFormatter {

    public static String format(String firstName, String lastName) {
        return firstName + " " + lastName;
    }

    public static String format(String prefix, String firstName, String middleName, String lastName, String suffix) {
        StringBuilder fullName = new StringBuilder();

        if (prefix != null && !prefix.isEmpty()) {
            fullName.append(prefix).append(" ");
        }
        if (firstName != null && !firstName.isEmpty()) {
            fullName.append(firstName).append(" ");
        }
        if (middleName != null && !middleName.isEmpty()) {
            fullName.append(middleName).append(" ");
        }
        if (lastName != null && !lastName.isEmpty()) {
            fullName.append(lastName);
        }
        if (suffix != null && !suffix.isEmpty()) {
            fullName.append(", ").append(suffix);
        }
        return fullName.toString().trim();
    }

    public static String format(String fullName) {
        return fullName;
    }
}
