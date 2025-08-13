package softuni.exam.models.dto;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.List;

@XmlRootElement(name = "mountaineers")
@XmlAccessorType(XmlAccessType.FIELD)
public class MountaineerImportDto {

    @XmlElement(name = "mountaineer")
    List<MountaineerDto> input;

    public List<MountaineerDto> getInput() {
        return input;
    }

    public void setInput(List<MountaineerDto> input) {
        this.input = input;
    }
}
