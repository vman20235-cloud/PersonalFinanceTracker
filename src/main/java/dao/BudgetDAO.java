package dao;

import model.Budget;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class BudgetDAO {

    private final String filePath;

    public BudgetDAO(String filePath) {
        this.filePath = filePath;
    }

    public boolean addOrUpdateBudget(Budget budget) {

        try {
            File file = new File(filePath);

            DocumentBuilderFactory factory =
                    DocumentBuilderFactory.newInstance();

            DocumentBuilder builder =
                    factory.newDocumentBuilder();

            Document document;

            if (file.exists() && file.length() > 0) {
                document = builder.parse(file);
            } else {
                document = builder.newDocument();

                Element root =
                        document.createElement("budgets");

                document.appendChild(root);
            }

            NodeList budgets =
                    document.getElementsByTagName("budget");

            for (int i = 0; i < budgets.getLength(); i++) {

                Element existingBudget =
                        (Element) budgets.item(i);

                int existingUserId =
                        Integer.parseInt(
                                existingBudget.getAttribute("userId")
                        );

                String existingCategory =
                        existingBudget.getAttribute("category");

                String existingMonth =
                        existingBudget.getAttribute("month");

                if (existingUserId == budget.getUserId()
                        && existingCategory.equalsIgnoreCase(
                        budget.getCategory())
                        && existingMonth.equals(budget.getMonth())) {

                    existingBudget.setAttribute(
                            "amount",
                            String.valueOf(budget.getAmount())
                    );

                    saveDocument(document, file);

                    return true;
                }
            }

            int newId = budgets.getLength() + 1;

            Element budgetElement =
                    document.createElement("budget");

            budgetElement.setAttribute(
                    "id",
                    String.valueOf(newId)
            );

            budgetElement.setAttribute(
                    "userId",
                    String.valueOf(budget.getUserId())
            );

            budgetElement.setAttribute(
                    "category",
                    budget.getCategory()
            );

            budgetElement.setAttribute(
                    "amount",
                    String.valueOf(budget.getAmount())
            );

            budgetElement.setAttribute(
                    "month",
                    budget.getMonth()
            );

            document.getDocumentElement()
                    .appendChild(budgetElement);

            saveDocument(document, file);

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    public List<Budget> getBudgetsByUser(int userId) {

        List<Budget> budgetList =
                new ArrayList<>();

        try {
            File file = new File(filePath);

            if (!file.exists() || file.length() == 0) {
                return budgetList;
            }

            DocumentBuilderFactory factory =
                    DocumentBuilderFactory.newInstance();

            DocumentBuilder builder =
                    factory.newDocumentBuilder();

            Document document =
                    builder.parse(file);

            NodeList budgets =
                    document.getElementsByTagName("budget");

            for (int i = 0; i < budgets.getLength(); i++) {

                Element element =
                        (Element) budgets.item(i);

                int storedUserId =
                        Integer.parseInt(
                                element.getAttribute("userId")
                        );

                if (storedUserId == userId) {

                    int id =
                            Integer.parseInt(
                                    element.getAttribute("id")
                            );

                    String category =
                            element.getAttribute("category");

                    double amount =
                            Double.parseDouble(
                                    element.getAttribute("amount")
                            );

                    String month =
                            element.getAttribute("month");

                    Budget budget =
                            new Budget(
                                    id,
                                    storedUserId,
                                    category,
                                    amount,
                                    month
                            );

                    budgetList.add(budget);
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return budgetList;
    }

    private void saveDocument(
            Document document,
            File file) throws Exception {

        TransformerFactory transformerFactory =
                TransformerFactory.newInstance();

        Transformer transformer =
                transformerFactory.newTransformer();

        transformer.setOutputProperty(
                OutputKeys.INDENT,
                "yes"
        );

        transformer.transform(
                new DOMSource(document),
                new StreamResult(file)
        );
    }
}
