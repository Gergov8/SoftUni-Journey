package com.example.advquerying.services;

import com.example.advquerying.entities.Ingredient;
import com.example.advquerying.repositories.IngredientRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class IngredientService {
    private final IngredientRepository ingredientRepository;

    public IngredientService(IngredientRepository ingredientRepository) {
        this.ingredientRepository = ingredientRepository;
    }

    public List<Ingredient> getAutocompleteOptions(String start) {
        //Validate start length?
        return ingredientRepository.findByNameStartingWith(start);
    }


    public List<Ingredient> findAll(String[] names) {
        List<String> input = Arrays.asList(names);

        return ingredientRepository.findByNameInOrderByPriceAsc(input);
    }

    @Transactional
    public void delete(String name) {
        ingredientRepository.deleteByName(name);
    }
}
