package com.pluralsight;

public class NameFormatter {

    private NameFormatter() {}

    public static String format(String firstName, String lastName) {
        return String.format("%s, %s", lastName, firstName);
    }

    public static String format(String prefix, String firstName, String middleName, String lastName, String suffix) {
        StringBuilder sb = new StringBuilder();

        if (!prefix.isEmpty()) sb.append(prefix).append(" ");
        sb.append(firstName).append(" ");
        if (!middleName.isEmpty()) sb.append(middleName).append(" ");
        sb.append(lastName);
        if (!suffix.isEmpty()) sb.append(", ").append(suffix);

        return sb.toString();
    }


    public static String format(String fullName) {

        String[] parts = fullName.split(", ");
        String nameWithoutSuffix = parts[0];
        String suffix = (parts.length > 1) ? parts[1] : "";

        String[] nameParts = nameWithoutSuffix.split(" ");

        String lastName = nameParts[nameParts.length - 1];
        String firstName = nameParts[0];

        return String.format("%s, %s%s",
                lastName,
                firstName,
                suffix.isEmpty() ? "" : ", " + suffix);
    }
}