package dao;

import model.User;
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

public class UserDAO {

    private final String filePath;

    public UserDAO(String filePath) {
        this.filePath = filePath;
    }

    public boolean registerUser(User user) {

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

                Element root = document.createElement("users");
                document.appendChild(root);
            }

            NodeList users =
                    document.getElementsByTagName("user");

            for (int i = 0; i < users.getLength(); i++) {

                Element existingUser =
                        (Element) users.item(i);

                String existingUsername =
                        existingUser.getAttribute("username");

                String existingEmail =
                        existingUser.getAttribute("email");

                if (existingUsername.equals(user.getUsername())
                        || existingEmail.equals(user.getEmail())) {

                    return false;
                }
            }

            Element userElement =
                    document.createElement("user");

            int newId = users.getLength() + 1;

            userElement.setAttribute(
                    "id",
                    String.valueOf(newId)
            );

            userElement.setAttribute(
                    "username",
                    user.getUsername()
            );

            userElement.setAttribute(
                    "email",
                    user.getEmail()
            );

            userElement.setAttribute(
                    "password",
                    user.getPassword()
            );

            document.getDocumentElement()
                    .appendChild(userElement);

            saveDocument(document, file);

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    public User findUser(
            String username,
            String password) {

        try {
            File file = new File(filePath);

            if (!file.exists() || file.length() == 0) {
                return null;
            }

            DocumentBuilderFactory factory =
                    DocumentBuilderFactory.newInstance();

            DocumentBuilder builder =
                    factory.newDocumentBuilder();

            Document document =
                    builder.parse(file);

            NodeList users =
                    document.getElementsByTagName("user");

            for (int i = 0; i < users.getLength(); i++) {

                Element userElement =
                        (Element) users.item(i);

                String storedUsername =
                        userElement.getAttribute("username");

                String storedPassword =
                        userElement.getAttribute("password");

                if (storedUsername.equals(username)
                        && storedPassword.equals(password)) {

                    int id = Integer.parseInt(
                            userElement.getAttribute("id")
                    );

                    String email =
                            userElement.getAttribute("email");

                    return new User(
                            id,
                            storedUsername,
                            email,
                            storedPassword
                    );
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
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

        DOMSource source =
                new DOMSource(document);

        StreamResult result =
                new StreamResult(file);

        transformer.transform(source, result);
    }
}
