package com.homework;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class Practice2_ShowPhoneInfo {

    public static void run() throws Exception {
        Path xml = Path.of("resources/收藏信息.xml");
        if (!Files.exists(xml)) {
            System.out.println("未找到 " + xml.toAbsolutePath() + "，请确认 resources 目录。");
            return;
        }

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();

        Document doc;
        try (InputStream in = Files.newInputStream(xml)) {
            doc = builder.parse(in);
        }
        doc.getDocumentElement().normalize();

        System.out.println("=== 练习2：显示手机品牌型号 ===");
        System.out.println("来源文件：" + xml.toAbsolutePath());

        NodeList brands = doc.getElementsByTagName("Brand");
        for (int i = 0; i < brands.getLength(); i++) {
            Element brand = (Element) brands.item(i);
            String name = brand.getAttribute("name");
            System.out.println("品牌：" + name);

            NodeList types = brand.getElementsByTagName("Type");
            for (int j = 0; j < types.getLength(); j++) {
                Element type = (Element) types.item(j);
                System.out.println("    型号：" + type.getAttribute("name"));
            }
        }
    }
}
