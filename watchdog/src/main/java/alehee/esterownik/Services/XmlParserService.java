package alehee.esterownik.Services;

import alehee.esterownik.Models.FurnaceConnectorResponse;
import alehee.esterownik.Models.eSterownikRegNode;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;

public final class XmlParserService {
    public static FurnaceConnectorResponse XmlToESterownikResponse(String xml) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        InputSource is = new InputSource(new StringReader(xml));
        Document document =  builder.parse(is);

        List<eSterownikRegNode> nodes = getRegNodes(document);

        return parseRegNodesToResponse(nodes);
    }

    private static List<eSterownikRegNode> getRegNodes(Document document) throws Exception {
        List<eSterownikRegNode> regNodes = new ArrayList<>();
        NodeList nodeList = document
                .getDocumentElement()
                .getElementsByTagName("device")
                .item(0)
                .getChildNodes();
        for (int i = 0; i < nodeList.getLength(); i++) {
            Node node = nodeList.item(i);
            if (node.getNodeType() == Node.ELEMENT_NODE) {
                String tid = node.getAttributes().getNamedItem("tid").getNodeValue();
                Double value = Double.parseDouble(node.getAttributes().getNamedItem("v").getNodeValue());
                regNodes.add(new eSterownikRegNode(tid, value));
            }
        }
        return regNodes;
    }

    private static FurnaceConnectorResponse parseRegNodesToResponse(List<eSterownikRegNode> nodes) throws Exception {
        FurnaceConnectorResponse response = new FurnaceConnectorResponse();

        for (eSterownikRegNode node : nodes) {
            if (node.getTid().equals("tkot_value")) {
                response.setFurnaceTemperature(node.getValue());
            }
            else if (node.getTid().equals("tsp_value")) {
                response.setExhaustTemperature(node.getValue());
            }
        }

        return response;
    }
}
