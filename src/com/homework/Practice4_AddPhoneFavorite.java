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
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;

public class Practice4_AddPhoneFavorite {

    public static void run() throws Exception {
        Path src = Path.of("resources/收藏信息.xml");
        if (!Files.exists(src)) {
            System.out.println("未找到 " + src.toAbsolutePath());
            return;
        }

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();

        Document doc;
        try (InputStream in = Files.newInputStream(src)) {
            doc = builder.parse(in);
        }
        doc.getDocumentElement().normalize();

        System.out.println("=== 练习4：添加手机收藏 ===");
        System.out.println("读取自：" + src.toAbsolutePath());

        Element root = doc.getDocumentElement();

        // 1. 添加新的 Brand：三星
        Element newBrand = doc.createElement("Brand");
        newBrand.setAttribute("name", "三星");

        // 2. 给 Brand 节点添加新的子标签 Type：Note4
        Element note4 = doc.createElement("Type");
        note4.setAttribute("name", "Note4");
        newBrand.appendChild(note4);

        // 3. 将 Brand 添加到 DOM 树中
        root.appendChild(newBrand);

        Path out = Path.of("output/收藏信息_练习4.xml");
        Files.createDirectories(out.getParent());

        Transformer transformer = TransformerFactory.newInstance().newTransformer();
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty(OutputKeys.ENCODING, "GB2312");
        transformer.setOutputProperty(OutputKeys.STANDALONE, "yes");

        try (var writer = new OutputStreamWriter(Files.newOutputStream(out), "GB2312")) {
            transformer.transform(new DOMSource(doc), new StreamResult(writer));
        }

        System.out.println("已写入：" + out.toAbsolutePath());
        System.out.println("--- 更新后的 XML 内容 ---");
        try (var reader = Files.newBufferedReader(out, Charset.forName("GB2312"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
    }
}
