package softuni.exam.util;

import jakarta.xml.bind.JAXBException;

public interface XmlParser {

    <T> T fromXml(String filePath, Class<T> tClass) throws JAXBException;
}
