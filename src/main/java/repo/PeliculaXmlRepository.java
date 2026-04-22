/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repo;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import model.Pelicula;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

/**
 *
 * @author davin
 */
public class PeliculaXmlRepository {
    public void guardar(List<Pelicula> lista, String ruta) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.newDocument();

        Element raiz = doc.createElement("peliculas");
        doc.appendChild(raiz);

        for (Pelicula p : lista) {
            Element pelicula = doc.createElement("pelicula");

            Element id = doc.createElement("id");
            id.setTextContent(p.getId());

            Element nombre = doc.createElement("nombre");
            nombre.setTextContent(p.getNombre());

            Element creador = doc.createElement("creador");
            creador.setTextContent(p.getDirector());

            Element anyo = doc.createElement("anio");
            anyo.setTextContent(String.valueOf(p.getAnio()));

            pelicula.appendChild(id);
            pelicula.appendChild(nombre);
            pelicula.appendChild(creador);
            pelicula.appendChild(anyo);

            raiz.appendChild(pelicula);
        }

        TransformerFactory tf = TransformerFactory.newInstance();
        Transformer transformer = tf.newTransformer();
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");

        DOMSource source = new DOMSource(doc);
        StreamResult result = new StreamResult(new File(ruta));
        transformer.transform(source, result);
    }

    public List<Pelicula> cargar(String ruta) throws Exception {
        List<Pelicula> lista = new ArrayList<>();
        File archivo = new File(ruta);

        if (!archivo.exists()) {
            return lista;
        }

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.parse(archivo);

        NodeList nodos = doc.getElementsByTagName("pelicula");

        for (int i = 0; i < nodos.getLength(); i++) {
            Element pelicula = (Element) nodos.item(i);

            String id = pelicula.getElementsByTagName("id").item(0).getTextContent();
            String nombre = pelicula.getElementsByTagName("nombre").item(0).getTextContent();
            String creador = pelicula.getElementsByTagName("creador").item(0).getTextContent();
            int anyo = Integer.parseInt(pelicula.getElementsByTagName("anyo").item(0).getTextContent());

            lista.add(new Pelicula(id, nombre, creador, anyo));
        }

        return lista;
    }
    
}
