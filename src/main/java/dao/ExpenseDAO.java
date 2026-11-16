package dao;

import model.Expense;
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

public class ExpenseDAO {

    private final String filePath;

    public ExpenseDAO(String filePath) {
        this.filePath = filePath;
    }

    public boolean addExpense(Expense expense) {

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
                        document.createElement("expenses");

                document.appendChild(root);
            }

            NodeList expenses =
                    document.getElementsByTagName("expense");


            // Check for duplicate expense
            for (int i = 0; i < expenses.getLength(); i++) {

                Element existingExpense =
                        (Element) expenses.item(i);

                int existingUserId =
                        Integer.parseInt(
                                existingExpense.getAttribute("userId")
                        );

                String existingCategory =
                        existingExpense.getAttribute("category");

                String existingDescription =
                        existingExpense.getAttribute("description");

                double existingAmount =
                        Double.parseDouble(
                                existingExpense.getAttribute("amount")
                        );

                String existingDate =
                        existingExpense.getAttribute("date");


                if (existingUserId == expense.getUserId()
                        && existingCategory.equalsIgnoreCase(
                                expense.getCategory())
                        && existingDescription.equalsIgnoreCase(
                                expense.getDescription())
                        && Double.compare(
                                existingAmount,
                                expense.getAmount()
                        ) == 0
                        && existingDate.equals(
                                expense.getDate())) {

                    return false;
                }
            }


            // Create new expense
            Element expenseElement =
                    document.createElement("expense");

            int newId =
                    expenses.getLength() + 1;


            expenseElement.setAttribute(
                    "id",
                    String.valueOf(newId)
            );

            expenseElement.setAttribute(
                    "userId",
                    String.valueOf(
                            expense.getUserId()
                    )
            );

            expenseElement.setAttribute(
                    "category",
                    expense.getCategory()
            );

            expenseElement.setAttribute(
                    "description",
                    expense.getDescription()
            );

            expenseElement.setAttribute(
                    "amount",
                    String.valueOf(
                            expense.getAmount()
                    )
            );

            expenseElement.setAttribute(
                    "date",
                    expense.getDate()
            );


            document.getDocumentElement()
                    .appendChild(expenseElement);


            saveDocument(document, file);

            return true;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }


    public List<Expense> getExpensesByUser(int userId) {

        List<Expense> expenseList =
                new ArrayList<>();

        try {

            File file = new File(filePath);

            if (!file.exists() || file.length() == 0) {

                return expenseList;
            }


            DocumentBuilderFactory factory =
                    DocumentBuilderFactory.newInstance();

            DocumentBuilder builder =
                    factory.newDocumentBuilder();

            Document document =
                    builder.parse(file);


            NodeList expenses =
                    document.getElementsByTagName("expense");


            for (int i = 0;
                 i < expenses.getLength();
                 i++) {

                Element element =
                        (Element) expenses.item(i);


                int storedUserId =
                        Integer.parseInt(
                                element.getAttribute(
                                        "userId"
                                )
                        );


                if (storedUserId == userId) {

                    int id =
                            Integer.parseInt(
                                    element.getAttribute(
                                            "id"
                                    )
                            );

                    String category =
                            element.getAttribute(
                                    "category"
                            );

                    String description =
                            element.getAttribute(
                                    "description"
                            );

                    double amount =
                            Double.parseDouble(
                                    element.getAttribute(
                                            "amount"
                                    )
                            );

                    String date =
                            element.getAttribute(
                                    "date"
                            );


                    Expense expense =
                            new Expense(
                                    id,
                                    storedUserId,
                                    category,
                                    description,
                                    amount,
                                    date
                            );


                    expenseList.add(expense);
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return expenseList;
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
