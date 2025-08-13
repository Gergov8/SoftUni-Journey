package sofuni.exam.models.dto;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.List;

@XmlRootElement(name = "moons")
@XmlAccessorType(XmlAccessType.FIELD)
public class MoonImportDto {

    @XmlElement(name = "moon")
    private List<MoonDto> input;

    public List<MoonDto> getInput() {
        return input;
    }

    public void setInput(List<MoonDto> input) {
        this.input = input;
    }
}
