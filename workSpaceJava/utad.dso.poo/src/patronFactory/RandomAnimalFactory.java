package patronFactory;

public class RandomAnimalFactory implements AnimalFactory{

    public static double getRandomDoubleBetweenRange(double min, double max) {
        return Math.random() * (max - min) + min;
    }

    @Override
    public Animal factoryAnimalMethod() {
        Animal randomAnimal;
        double experimentoAleatorio = getRandomDoubleBetweenRange(0, 100);
        if(experimentoAleatorio < 50){
            randomAnimal = new Cat();
        }else{
            randomAnimal = new Doggo();
        }
        return randomAnimal;
    }
}