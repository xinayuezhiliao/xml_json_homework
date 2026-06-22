package com.homework;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.OutputStreamWriter;
import java.nio.file.Files;
import java.nio.file.Path;

public class Practice3_SavePhoneInfoToFile {

    public static void run() throws Exception {
        Document doc = buildPhoneInfoInMemory();

        Path out = Path.of("output/收藏信息_练习3.xml");
        Files.createDirectories(out.getParent());

        // 1. 创建 Transformer 对象
        Transformer transformer = TransformerFactory.newInstance().newTransformer();

        // 2. 创建 DOMSource 对象（包含 XML 信息）
        DOMSource source = new DOMSource(doc);

        // 3. 设置输出属性
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty(OutputKeys.ENCODING, "GB2312");
        transformer.setOutputProperty(OutputKeys.STANDALONE, "yes");

        // 4. 创建 StreamResult 对象（包含保存文件的信息）
        try (var writer = new OutputStreamWriter(Files.newOutputStream(out), "GB2312")) {
            StreamResult result = new StreamResult(writer);
            // 5. 将 XML 保存到指定文件中
            transformer.transform(source, result);
        }

        System.out.println("=== 练习3：将手机收藏信息保存到文件 ===");
        System.out.println("已生成：" + out.toAbsolutePath());
        System.out.println("--- XML 内容（按 GB2312 读出） ---");
        try (var reader = Files.newBufferedReader(out, java.nio.charset.Charset.forName("GB2312"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
    }

    private static Document buildPhoneInfoInMemory() throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.newDocument();

        Element root = doc.createElement("PhoneInfo");
        doc.appendChild(root);

        root.appendChild(buildBrand(doc, "华为", "U8650", "HW123", "HW321"));
        root.appendChild(buildBrand(doc, "苹果", "iPhone4"));
        return doc;
    }

    private static Element buildBrand(Document doc, String name, String... types) {
        Element brand = doc.createElement("Brand");
        brand.setAttribute("name", name);
        for (String t : types) {
            Element type = doc.createElement("Type");
            type.setAttribute("name", t);
            brand.appendChild(type);
        }
        return brand;
    }
}
