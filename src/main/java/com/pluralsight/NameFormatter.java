package com.pluralsight;

public class NameFormatter {

    private NameFormatter() {
    }

    public static String format(String firstName, String lastName) {
        StringBuilder stringBuilder = new StringBuilder();

        stringBuilder.append(lastName).append(", ");
        stringBuilder.append(firstName);

        return stringBuilder.toString();
    }

    public static String format(String prefix,
                                String firstName,
                                String middleName,
                                String lastName,
                                String suffix) {

        char firstLetterMiddleName = middleName.charAt(0);

        StringBuilder stringBuilder = new StringBuilder();

        stringBuilder.append(lastName).append(", ");
        stringBuilder.append(prefix).append(". ");
        stringBuilder.append(firstName).append(" ");
        stringBuilder.append(firstLetterMiddleName).append(", ");
        stringBuilder.append(suffix);

        return stringBuilder.toString();
    }

    public static String format(String fullName) {
        int spaceIndex = fullName.indexOf(" ");
        String firstName = fullName.substring(0, spaceIndex);
        String lastName = fullName.substring(spaceIndex + 1);

        StringBuilder stringBuilder = new StringBuilder();

        stringBuilder.append(lastName).append(", ");
        stringBuilder.append(firstName);

        return stringBuilder.toString();
    }
}
