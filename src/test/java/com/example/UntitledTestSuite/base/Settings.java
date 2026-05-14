package com.example.UntitledTestSuite.base;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;

public final class Settings {
    public static final String BASE_URL;
    public static final String LOGIN;
    public static final String PASSWORD;

    static {
        try {
            File file = new File("settings.xml");
            if (!file.exists()) throw new RuntimeException("settings.xml not found");
            Document doc = DocumentBuilderFactory.newInstance()
                    .newDocumentBuilder().parse(file);
            Element root = doc.getDocumentElement();
            BASE_URL = root.getElementsByTagName("BaseUrl").item(0).getTextContent();
            LOGIN    = root.getElementsByTagName("Login").item(0).getTextContent();
            PASSWORD = root.getElementsByTagName("Password").item(0).getTextContent();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private Settings() {}
}