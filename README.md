# XML 作业（XML & JSON 作业.docx）

JDK 21 + 原生 Java XML（JAXP DOM）实现。每个练习对应一个类，`Main` 一次性演示全部。

## 项目结构

```
XML_JSON_Homework/
├── src/com/homework/
│   ├── Main.java                              入口
│   ├── Practice1_CreateStudentScoreXML.java   练习1：编写学生成绩 XML
│   ├── Practice2_ShowPhoneInfo.java           练习2：显示手机品牌型号
│   ├── Practice3_SavePhoneInfoToFile.java     练习3：Transformer 保存到文件
│   └── Practice4_AddPhoneFavorite.java        练习4：DOM 树新增品牌/型号
└── resources/
    └── 收藏信息.xml                           练习 2/3/4 的输入数据（GB2312 编码）
```

## 在 IDEA 中运行

1. `File → Open` → 选 `XML_JSON_Homework` 文件夹
2. IDEA 会自动识别为 Java 项目；若没有，手动 `File → Project Structure → Project SDK` 选 **JDK 21**
3. 右键 `src/com/homework/Main.java` → `Run 'Main.main()'`

## 命令行运行

```powershell
$env:JAVA_HOME = "D:\ProgramFiles\Java\jdk-21"
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
chcp 65001
[Console]::OutputEncoding = [System.Text.Encoding]::UTF8
$env:JAVA_TOOL_OPTIONS = "-Dfile.encoding=UTF-8"

cd D:\test\test13\XML_JSON_Homework
javac -encoding UTF-8 -d out src\com\homework\*.java
java -cp out com.homework.Main
```

运行后会在 `output/` 下生成：
- `学生成绩.xml`（练习1）
- `收藏信息_练习3.xml`（练习3）
- `收藏信息_练习4.xml`（练习4，含新增"三星 - Note4"）

## 关键技术点

- `javax.xml.parsers.DocumentBuilder` — DOM 解析 / 构建
- `javax.xml.transform.Transformer` + `DOMSource` + `StreamResult` — XML 持久化（练习3 步骤对照）
- DOM 树的 `createElement` / `setAttribute` / `appendChild`（练习4）
- 全部按作业要求使用 `GB2312` 编码写出
