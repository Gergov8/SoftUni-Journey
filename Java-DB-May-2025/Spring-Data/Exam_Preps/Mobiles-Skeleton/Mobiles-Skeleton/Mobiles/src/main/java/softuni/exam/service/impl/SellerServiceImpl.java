package softuni.exam.service.impl;

import com.google.gson.Gson;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import softuni.exam.models.dto.SellerInputDto;
import softuni.exam.models.entity.Seller;
import softuni.exam.repository.SellerRepository;
import softuni.exam.service.SellerService;
import softuni.exam.util.ValidationUtil;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Watchable;

@Service
public class SellerServiceImpl implements SellerService {

    private final SellerRepository repository;
    private final Gson gson;
    private final ValidationUtil validator;
    private final ModelMapper modelMapper;


    public SellerServiceImpl(SellerRepository sellerRepository, Gson gson, ValidationUtil validator, ModelMapper modelMapper) {
        this.repository = sellerRepository;
        this.gson = gson;
        this.validator = validator;
        this.modelMapper = modelMapper;
    }

    @Override
    public boolean areImported() {
        return repository.count() > 0;
    }

    @Override
    public String readSellersFromFile() throws IOException {
        Path path = Paths.get("src/main/resources/files/json/sellers.json");
        return Files.readString(path);
    }

    @Override
    public String importSellers() throws IOException {


        // 1. Parse sellers.json -> SellerInputDto[]
        SellerInputDto[] inputDtos = gson.fromJson(readSellersFromFile(), SellerInputDto[].class);

        //3.
        StringBuilder sb = new StringBuilder();

        // 2. Create a seller for each input DTO (Keep track of the success)
        for (SellerInputDto inputDto : inputDtos) {
            Seller createdSeller = create(inputDto);

            if (createdSeller == null) sb.append(String.format("Invalid seller%n"));
            else sb.append(String.format("Successfully imported seller %s %s%n", createdSeller.getFirstName(), createdSeller.getLastName()));
        }

        // 3. Prepare the output
        return sb.toString();
    }

    @Override
    public Seller getReferenceById(Long id) {
        return repository.getReferenceById(id);
    }

    private Seller create(SellerInputDto inputDto) {
        if (!validator.isValid(inputDto)) {
            return null;
        }

        try {
            Seller seller = modelMapper.map(inputDto, Seller.class);
            repository.save(seller);

            return seller;
        } catch (Exception e) {
            return null;
        }
    }
}
