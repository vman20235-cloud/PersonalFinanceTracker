package dao;

import model.Income;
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

public class IncomeDAO {

    private final String filePath;

    public IncomeDAO(String filePath) {
        this.filePath = filePath;
    }

    public boolean addIncome(Income income) {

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
                        document.createElement("incomes");

                document.appendChild(root);
            }

            NodeList incomes =
                    document.getElementsByTagName("income");


            // Check for duplicate income
            for (int i = 0; i < incomes.getLength(); i++) {

                Element existingIncome =
                        (Element) incomes.item(i);

                int existingUserId =
                        Integer.parseInt(
                                existingIncome.getAttribute("userId")
                        );

                String existingSource =
                        existingIncome.getAttribute("source");

                double existingAmount =
                        Double.parseDouble(
                                existingIncome.getAttribute("amount")
                        );

                String existingDate =
                        existingIncome.getAttribute("date");


                if (existingUserId == income.getUserId()
                        && existingSource.equalsIgnoreCase(
                                income.getSource())
                        && Double.compare(
                                existingAmount,
                                income.getAmount()
                        ) == 0
                        && existingDate.equals(
                                income.getDate())) {

                    return false;
                }
            }


            // Create new income
            Element incomeElement =
                    document.createElement("income");

            int newId =
                    incomes.getLength() + 1;

            incomeElement.setAttribute(
                    "id",
                    String.valueOf(newId)
            );

            incomeElement.setAttribute(
                    "userId",
                    String.valueOf(
                            income.getUserId()
                    )
            );

            incomeElement.setAttribute(
                    "source",
                    income.getSource()
            );

            incomeElement.setAttribute(
                    "amount",
                    String.valueOf(
                            income.getAmount()
                    )
            );

            incomeElement.setAttribute(
                    "date",
                    income.getDate()
            );


            document.getDocumentElement()
                    .appendChild(incomeElement);


            saveDocument(document, file);

            return true;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }


    public List<Income> getIncomesByUser(int userId) {

        List<Income> incomes =
                new ArrayList<>();

        try {

            File file = new File(filePath);

            if (!file.exists() || file.length() == 0) {

                return incomes;
            }


            DocumentBuilderFactory factory =
                    DocumentBuilderFactory.newInstance();

            DocumentBuilder builder =
                    factory.newDocumentBuilder();

            Document document =
                    builder.parse(file);


            NodeList incomeNodes =
                    document.getElementsByTagName("income");


            for (int i = 0;
                 i < incomeNodes.getLength();
                 i++) {

                Element incomeElement =
                        (Element) incomeNodes.item(i);


                int storedUserId =
                        Integer.parseInt(
                                incomeElement.getAttribute(
                                        "userId"
                                )
                        );


                if (storedUserId == userId) {

                    int incomeId =
                            Integer.parseInt(
                                    incomeElement.getAttribute(
                                            "id"
                                    )
                            );

                    String source =
                            incomeElement.getAttribute(
                                    "source"
                            );

                    double amount =
                            Double.parseDouble(
                                    incomeElement.getAttribute(
                                            "amount"
                                    )
                            );

                    String date =
                            incomeElement.getAttribute(
                                    "date"
                            );


                    Income income =
                            new Income(
                                    incomeId,
                                    storedUserId,
                                    source,
                                    amount,
                                    date
                            );


                    incomes.add(income);
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return incomes;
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
