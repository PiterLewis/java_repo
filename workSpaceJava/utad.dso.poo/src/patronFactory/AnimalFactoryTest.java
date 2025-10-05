package patronFactory;

public class AnimalFactoryTest {
    public static void main(String[] args) {
        Animal[] animals = new Animal[100];
        AnimalFactory animalFactory = new RandomAnimalFactory();
        for (int i = 0; i < animals.length; i++) {
            animals[i] = animalFactory.factoryAnimalMethod();
        }

        for(int i = 0; i < animals.length; i++){
            System.out.println(animals[i]);
        }

        AnimalFactory animalFactory2 = new OverCatsPopulatedAnimalFactory();
        for(int i = 0; i < animals.length; i++){
            animals[i] = animalFactory.factoryAnimalMethod();
        }

        for(int i = 0; i < animals.length; i++){
            System.out.println(animals[i]);
        }
    }
}
