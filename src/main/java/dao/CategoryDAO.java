package dao;

import model.Category;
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

public class CategoryDAO {

    private final String filePath;

    public CategoryDAO(String filePath) {
        this.filePath = filePath;
    }

    public boolean addCategory(Category category) {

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
                        document.createElement("categories");

                document.appendChild(root);
            }

            NodeList categories =
                    document.getElementsByTagName("category");

            for (int i = 0; i < categories.getLength(); i++) {

                Element existingCategory =
                        (Element) categories.item(i);

                int existingUserId =
                        Integer.parseInt(
                                existingCategory.getAttribute("userId")
                        );

                String existingName =
                        existingCategory.getAttribute("name");

                if (existingUserId == category.getUserId()
                        && existingName.equalsIgnoreCase(
                        category.getName())) {

                    return false;
                }
            }

            int newId = categories.getLength() + 1;

            Element categoryElement =
                    document.createElement("category");

            categoryElement.setAttribute(
                    "id",
                    String.valueOf(newId)
            );

            categoryElement.setAttribute(
                    "userId",
                    String.valueOf(category.getUserId())
            );

            categoryElement.setAttribute(
                    "name",
                    category.getName()
            );

            document.getDocumentElement()
                    .appendChild(categoryElement);

            saveDocument(document, file);

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    public List<Category> getCategoriesByUser(int userId) {

        List<Category> categoryList =
                new ArrayList<>();

        try {
            File file = new File(filePath);

            if (!file.exists() || file.length() == 0) {
                return categoryList;
            }

            DocumentBuilderFactory factory =
                    DocumentBuilderFactory.newInstance();

            DocumentBuilder builder =
                    factory.newDocumentBuilder();

            Document document =
                    builder.parse(file);

            NodeList categories =
                    document.getElementsByTagName("category");

            for (int i = 0; i < categories.getLength(); i++) {

                Element element =
                        (Element) categories.item(i);

                int storedUserId =
                        Integer.parseInt(
                                element.getAttribute("userId")
                        );

                if (storedUserId == userId) {

                    int id =
                            Integer.parseInt(
                                    element.getAttribute("id")
                            );

                    String name =
                            element.getAttribute("name");

                    Category category =
                            new Category(
                                    id,
                                    storedUserId,
                                    name
                            );

                    categoryList.add(category);
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return categoryList;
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
