package com.example.UntitledTestSuite.model;

import org.w3c.dom.*;
import javax.xml.parsers.*;
import java.io.File;
import java.util.*;

public class OrderAdressDataList {

    public static List<OrderAdressData> fromXml(String filePath) throws Exception {
        List<OrderAdressData> list = new ArrayList<>();
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.parse(new File(filePath));
        NodeList nodes = doc.getElementsByTagName("OrderAdressData");
        for (int i = 0; i < nodes.getLength(); i++) {
            Element el = (Element) nodes.item(i);
            String city    = el.getElementsByTagName("City").item(0).getTextContent();
            String address = el.getElementsByTagName("Address").item(0).getTextContent();
            String phone   = el.getElementsByTagName("PhoneNumber").item(0).getTextContent();
            String zip     = el.getElementsByTagName("ZipPostalCode").item(0).getTextContent();
            list.add(new OrderAdressData(city, address, phone, zip));
        }
        return list;
    }
}