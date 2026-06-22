package com.homework;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.file.Files;
import java.nio.file.Path;

public class Practice1_CreateStudentScoreXML {

    private static final String[][] DATA = {
            {"王显明", "75", "80"},
            {"宋佳",   "75", "88"}
    };

    public static void run() throws Exception {
        Document doc = buildDocument();
        Path out = Path.of("output/学生成绩.xml");
        Files.createDirectories(out.getParent());
        writeToFile(doc, out);
        System.out.println("=== 练习1：编写学生成绩 XML ===");
        System.out.println("已生成：" + out.toAbsolutePath());
        System.out.println("--- XML 内容（按 GB2312 读出） ---");
        try (var reader = Files.newBufferedReader(out, java.nio.charset.Charset.forName("GB2312"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
    }

    private static Document buildDocument() throws ParserConfigurationException {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.newDocument();

        Element root = doc.createElement("Students");
        doc.appendChild(root);

        for (String[] row : DATA) {
            Element student = doc.createElement("Student");
            student.appendChild(textEl(doc, "name",         row[0]));
            student.appendChild(textEl(doc, "expectedScore", row[1]));
            student.appendChild(textEl(doc, "actualScore",   row[2]));
            root.appendChild(student);
        }
        return doc;
    }

    private static Element textEl(Document doc, String tag, String value) {
        Element el = doc.createElement(tag);
        el.appendChild(doc.createTextNode(value));
        return el;
    }

    private static void writeToFile(Document doc, Path file) throws TransformerException, java.io.IOException {
        Transformer transformer = TransformerFactory.newInstance().newTransformer();
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty(OutputKeys.ENCODING, "GB2312");
        transformer.setOutputProperty(OutputKeys.STANDALONE, "yes");
        try (var writer = new OutputStreamWriter(new FileOutputStream(file.toFile()), "GB2312")) {
            transformer.transform(new DOMSource(doc), new StreamResult(writer));
        }
    }
}
