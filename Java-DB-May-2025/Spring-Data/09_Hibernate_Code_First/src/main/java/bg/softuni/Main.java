package bg.softuni;

import bg.softuni.entities.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // @Entity
        // @Table - configure name of the table
        // @Column - configure columns (name, type, nullability)
        // @Id


        EntityManagerFactory emf = Persistence.createEntityManagerFactory("labs");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();

        Bike bike = new Bike();
        bike.setModel("BMX");
        em.persist(bike);

        Car car = new Car();
        car.setModel("Audi");
        car.setSeats(4);
        car.setFuelType("Gasoline");
        em.persist(car);

        Plane plane = new Plane();
        plane.setModel("Boeing 747");
        plane.setPassengerCapacity(1000);
        plane.setFuelType("Gasoline");
        em.persist(plane);

        Truck truck = new Truck();
        truck.setModel("Scania");
        truck.setLoadCapacity(2.5);
        truck.setFuelType("Gasoline");
        em.persist(truck);

        em.getTransaction().commit();

        TypedQuery<Vehicle> query = em.createQuery("SELECT v FROM Vehicle as v", Vehicle.class);
        List<Vehicle> result = query.getResultList();

        System.out.println(result.size());

        em.getTransaction().begin();

        Label label = new Label();
        label.setName("Smooth and long hair");


        ProductionBatch batch = new ProductionBatch();
        batch.setDate(LocalDate.now().atStartOfDay());
        em.persist(batch);

        Ingredient ingredient1 = new Ingredient();
        ingredient1.setName("Salt");
        em.persist(ingredient1);

        Ingredient ingredient2 = new Ingredient();
        ingredient2.setName("Sugar");
        em.persist(ingredient2);

        Ingredient ingredient3 = new Ingredient();
        ingredient3.setName("Eggs");
        em.persist(ingredient3);

        Shampoo shampoo = new Shampoo();
        shampoo.setBrand("The best shampoo company");
        shampoo.setLabel(label);
        shampoo.setBatch(batch);
        shampoo.setIngredients(new HashSet<>(List.of(ingredient1, ingredient2, ingredient3)));
        em.persist(shampoo);

        em.getTransaction().commit();

        em.clear();

        TypedQuery<Shampoo> shampooQuery = em.createQuery("select s from Shampoo as s", Shampoo.class);
        List<Shampoo> shampoos = shampooQuery.getResultList();

        for (Shampoo s : shampoos) {
            System.out.printf("Shampoo #%d%n", s.getId());
            System.out.printf("%s - %s - %s%n", s.getBrand(), s.getLabel().getName(), s.getBatch().getDate());
        }
    }
}