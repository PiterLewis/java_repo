# Pequeña memoria del proyecto
El proyecto se basa en el desarrollo de un sistema de clases e interfaces que apliquen el patrón Strategy. 

Se ha empleado Eclipse, con el plugin de PlantUML, para la creación del diagrama de clases. 

#  Objetivo del Proyecto
El propósito es simular las consultas médicas en una *guardería*, donde dos doctores (DoctorWangEstrategia y DoctorFongEstrategia) ofrecen sus servicios en días específicos del mes:

- **Día 15**: Atiende el *Doctor Wang*.
- **Día 28**: Atiende el *Doctor Fong*.
- **Días restantes**: No hay doctor disponible (NoHayDoctor).

Cada doctor proporciona los siguientes servicios:
- **Examinación de niños** (examinarNinios()).
- **Envío de facturas** (enviarFactura()).
- **Envío de resultados médicos** (enviarResultado()).

El sistema permite cambiar dinámicamente la estrategia de consulta sin alterar la lógica central de la guardería.

---

#  Implementación del Patrón Strategy
El patrón Strategy se implementa mediante:

1. *Interfaz Consulta* → Define los métodos estándar de la consulta.
2. *Clases concretas (DoctorWangEstrategia, DoctorFongEstrategia, NoHayDoctor)* → Implementan la interfaz con comportamientos específicos.
3. *Clase Guarderia* → Actúa como el *contexto*, permitiendo asignar y cambiar la estrategia de consulta en tiempo de ejecución.


Como alternativa, se me ocurre que podríamos haber implementado un método estático en la clase ProbarEstrategias que devuelva la estrategia a utilizar en función del día del mes, y en el for loop de ProbarEstrategias, en lugar de instanciar la estrategia con new, podríamos haber llamado a ese método estático.

```java
    public static Consulta obtenerEstrategia(int dia) {
            if (dia == 15) {
                return new DoctorWangEstrategia();
            } else if (dia == 28) {
                return new DoctorFongEstrategia();
            } else {
                return new NoHayDoctor();
            }
    }

```java
public class ProbarEstrategias {
    public static void main(String[] args) {
        Guarderia jornada = new Guarderia();

       
        for (int dia = 1; dia <= 30; dia++) {
            System.out.println("\n📅 Día " + dia + " en la guardería:");

            /* Seleccionamos la estrategia con el método que indiqué */
            jornada.setConsulta(obtenerEstrategia(dia));

            
            jornada.realizarConsulta();
        }
    }
}