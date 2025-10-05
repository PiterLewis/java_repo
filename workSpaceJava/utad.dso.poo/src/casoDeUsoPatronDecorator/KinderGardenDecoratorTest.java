package casoDeUsoPatronDecorator;

public class KinderGardenDecoratorTest {
    public static void main(String[] args) {
        KinderGarden kinderGarden = new KinderGarden();
        
        RewardComponent ines = new KinderGardenBaby("Ines", 1);
        RewardComponent kike = new KinderGardenBaby("Enrique", "Kike", 2);
        
        //decoramos a Ines con un Sticker (podría haber considerado la abstract class como sticker y no tener que añadir nada, sino suponer que la contienen
        //el problema es que al no ser instanciable la clase, si no consiguen decorado de otros premios, nunca van a obtener sticker como tal.
        ines = new StickerRewardComponent(ines);

        //decoramos a Ines con un Sticker (podría haber considerado la abstract class como sticker y no tener que añadir nada ahora, sino suponer que la contienen
        //el problema es que al no ser instanciable la clase, si no consiguen decorado de otros premios, nunca van a obtener sticker como tal.
        kike = new StickerRewardComponent(kike);
        
        //aniadimos los bebés al array de Guardería
        kinderGarden.getBabies().add(kike);
        kinderGarden.getBabies().add(ines);

        kinderGarden.checkBabies();
        
        //creamos el libro para el ganador despues de revisar los bebés
        Book book4winner = new Book("Design Patterns", "Gang of four", BookState.ESTABIEN);
        
        //ines recibe el certificado de buena conducta
        for (int i = 0; i < kinderGarden.getBabies().size(); i++) {
            RewardComponent baby = kinderGarden.getBabies().get(i);
            RewardComponent base;

            //obtenemos la instancia base del bebé decorado
            if (baby instanceof RewardDecorator) {
                base = ((RewardDecorator) baby).getBaseComponent();
            } else {
                base = baby;
            }

            //verificar si es Ines usando el getter del nombre
            if (base instanceof KinderGardenBaby && ((KinderGardenBaby) base).getFirstName().equals("Ines")) {
                baby = new CertificateReward(baby);
                kinderGarden.getBabies().set(i, baby); //seteamos la nueva clase decorada en el puesto de ines
                kinderGarden.checkBabies(); //pasamos consulta

                baby = new WeekReward(baby); //decoramos el decorado
                kinderGarden.getBabies().set(i, baby); //seteamos de nuevo
                kinderGarden.checkBabies(); //pasamos consulta

                baby = new BookReward(baby, book4winner); //le entregamos el premio del libro
                kinderGarden.getBabies().set(i, baby); //seteamos de nuevo
                kinderGarden.checkBabies(); //pasamos consulta
                break; //podemos romper el bucle o decorar otros elementos del array
            }
        }
        //para preguntar por el titulo del libro -> book4winner.getTitle();
    }
}