package service;

public class DataPath {

    private static final String DATA_FOLDER =
            System.getProperty("user.home")
            + "/PersonalFinanceTrackerData";

    public static String getUsersFile() {
        return DATA_FOLDER + "/users.xml";
    }

    public static String getIncomesFile() {
        return DATA_FOLDER + "/incomes.xml";
    }

    public static String getExpensesFile() {
        return DATA_FOLDER + "/expenses.xml";
    }

    public static String getCategoriesFile() {
        return DATA_FOLDER + "/categories.xml";
    }

    public static String getBudgetsFile() {
        return DATA_FOLDER + "/budgets.xml";
    }
}
