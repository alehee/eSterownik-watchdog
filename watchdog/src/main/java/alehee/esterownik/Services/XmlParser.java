package alehee.esterownik.Services;

import alehee.esterownik.Models.Responses.eSterownikResponse;
import org.w3c.dom.Document;
import org.xml.sax.InputSource;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.StringReader;

public final class XmlParser {
    public static eSterownikResponse XmlToESterownikResponse(String xml) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        InputSource is = new InputSource(new StringReader(xml));
        Document doc =  builder.parse(is);
        return new eSterownikResponse(0d);
    }
}
