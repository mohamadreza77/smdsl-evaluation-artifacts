import java.nio.file.*;
import java.util.*;
import javax.xml.parsers.*;
import org.w3c.dom.*;
/** Read-only, standard-JDK structural query runner for the frozen SMDSL XMI.
 * No evidence record, names of platforms or free text is used in selection.
 * Not an EMF conformance validator. Model IDs are used for external verification.
 */
public class FrozenModelQueries {
    static final String XMI="http://www.omg.org/XMI", XSI="http://www.w3.org/2001/XMLSchema-instance";
    static final String NS="smdsl_updated_updated_uri";
    static String id(Element e){return e.getAttributeNS(XMI,"id");}
    static String type(Element e){String t=e.getAttributeNS(XSI,"type"); if(t.isEmpty()) return ""; int i=t.indexOf(':'); if(i<0 || !NS.equals(e.lookupNamespaceURI(t.substring(0,i)))) throw new IllegalArgumentException("Unexpected type: "+t); return t.substring(i+1);}
    static Element child(Element e,String name){Element result=null; for(Node n=e.getFirstChild();n!=null;n=n.getNextSibling()) if(n instanceof Element x && name.equals(x.getLocalName())){if(result!=null)throw new IllegalArgumentException("Multiple "+name);result=x;}return result;}
    static String refs(Element e,String attr,Map<String,Element> ids){String val=e.getAttribute(attr).trim();if(val.isEmpty())return "";for(String ref:val.split("\\s+"))if(!ids.containsKey(ref))throw new IllegalArgumentException("Unknown ref: "+ref);return val;}
    static String esc(String s){return "\""+s.replace("\"","\"\"")+"\"";}
    static void row(String... a){System.out.println(String.join(",",Arrays.stream(a).map(FrozenModelQueries::esc).toList()));}
    public static void main(String[] args)throws Exception{
        row("Case","Query","CorrespondenceID","ComplexityID","Name","SourceFeatureIDs","RelatedFeatureIDs","StructuralValue");
        for(String arg:args){Path p=Path.of(arg);String name=p.getFileName().toString().replaceFirst("\\.model$","");
            var f=DocumentBuilderFactory.newInstance(); f.setNamespaceAware(true);f.setFeature("http://apache.org/xml/features/disallow-doctype-decl",true); f.setFeature("http://xml.org/sax/features/external-general-entities",false);f.setFeature("http://xml.org/sax/features/external-parameter-entities",false);f.setAttribute("http://javax.xml.XMLConstants/property/accessExternalDTD","");f.setAttribute("http://javax.xml.XMLConstants/property/accessExternalSchema","");
            Document doc=f.newDocumentBuilder().parse(p.toFile()); Element root=doc.getDocumentElement(); if(!NS.equals(root.getNamespaceURI())||!"Migration".equals(root.getLocalName()))throw new IllegalArgumentException("Wrong root");
            NodeList elements=doc.getElementsByTagName("*");Map<String,Element> ids=new HashMap<>();for(int i=0;i<elements.getLength();i++){Element e=(Element)elements.item(i);String id=id(e);if(!id.isEmpty()&&ids.put(id,e)!=null)throw new IllegalArgumentException("Duplicate ID: "+id);type(e);}
            for(int i=0;i<elements.getLength();i++){Element e=(Element)elements.item(i);String t=type(e), cid=id(e), label=e.getAttribute("name");
                if(t.equals("Transformation")){Element a=child(e,"complexity");if(a==null)throw new IllegalArgumentException("Missing complexity: "+cid);String at=type(a), source=refs(e,"sourceFeature",ids),targets=refs(e,"targetFeature",ids);if(source.isEmpty())throw new IllegalArgumentException("Missing source: "+cid);
                    if(at.equals("NoDirectMapping"))row(name,"CBQ-01",cid,id(a),label,source,refs(a,"possibleApproximation",ids),at);
                    // CBQ-04 diagnostic: retrieve ALL mandatory complexity values, not claimed source evidence.
                    if(!Set.of("FullAutomation","OperatorHelp","NoDirectMapping").contains(at))throw new IllegalArgumentException("Unexpected complexity: "+at);
                    String kind=a.getAttribute("kind");if(!at.equals("FullAutomation")&&kind.isEmpty())kind="MIX"; // first HelpType literal in frozen Ecore
                    row(name,"CBQ-04",cid,id(a),label,source,targets,at+(at.equals("FullAutomation")?"":"/"+kind));
                }else if(t.equals("Bridge")){String cleanup=e.getAttribute("cleanupRequired");if(cleanup.isEmpty())cleanup="false";if(!Set.of("true","false").contains(cleanup))throw new IllegalArgumentException("Bad cleanup value");row(name,"CBQ-05",cid,"",label,"",refs(e,"bridgeFeatures",ids),cleanup);}
            }
        }
    }
}
