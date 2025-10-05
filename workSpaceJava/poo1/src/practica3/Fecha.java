package practica3;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;

import practica4.Lampara;

public class Fecha implements Comparable<Fecha> {

    public final static String[] MESES = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};
    
    private Integer dia;
    private Integer mes;
    private Integer año;
    
    // Constructores
    
    public Fecha() 
    {
        this(Calendar.getInstance().get(Calendar.DAY_OF_MONTH));
    }
    
    public Fecha(String dia) 
    {
        this(Integer.parseInt(dia));
    }
    
    public Fecha(Integer dia) 
    {
        this(dia, Calendar.getInstance().get(Calendar.MONTH) + 1);
    }
    
    public Fecha(Integer dia, Integer mes) 
    {
        this(dia, mes, Calendar.getInstance().get(Calendar.YEAR));
    }
    
    public Fecha(Integer dia, Integer mes, Integer año)
    {
        this.dia = dia;
        this.mes = mes;
        this.año = año;
    }
    
    
    // Getters and setters
    public Integer getDia() 
    {
        return dia;
    }

    public void setDia(Integer dia)
    {
        this.dia = dia;
    }

    public Integer getMes() 
    {
        return mes;
    }

    public void setMes(Integer mes)
    {
        this.mes = mes;
    }

    public Integer getAño()
    {
        return año;
    }

    public void setAño(Integer año)
    {
        this.año = año;
    }

    public static String[] getMeses() 
    {
        return MESES;
    }

    
    @Override
    public String toString() 
    {
        return "Fecha [dia=" + dia + ", mes=" + mes + ", año=" + año + "]";
    }

    private String numMesANombre(int numMes)
    {
        return MESES[numMes - 1];
    }
    
   
    @Override
    public int compareTo(Fecha otraFecha) 
    {
        int comparacion = 0;
        
        if (this.año > otraFecha.año)
            comparacion = 1;
        else if (this.año < otraFecha.año)
            comparacion = -1;
        else if (this.mes > otraFecha.mes)
            comparacion = 1;
        else if (this.mes < otraFecha.mes)
            comparacion = -1;
        else if (this.dia > otraFecha.dia)
            comparacion = 1;
        else if (this.dia < otraFecha.dia)
            comparacion = -1;

        return comparacion; 
    }
    
    public boolean esAnterior(Fecha otraFecha) 
    {
        return this.compareTo(otraFecha) < 0;
    }
    
    public boolean esPosterior(Fecha otraFecha) 
    {
        return this.compareTo(otraFecha) > 0;
    }

    public Integer diasMes()
    {
        return diasMes(this.año, this.mes);
    }
    
    public Integer diasMes(Integer year, Integer month) 
    {
        int dias = 30;
        switch (month)
        {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                dias = 31;
                break;
            case 2:
                if ((year % 4 == 0) && ((year % 100 != 0) || (year % 400 == 0))) 
                {
                    dias = 29;
                } else {
                    dias = 28;
                }
                break;
        }
        return dias;
    }
    
    @Override
    public boolean equals(Object otroObjeto) 
    {
        boolean iguales = false;
        
        if (otroObjeto instanceof Fecha)
        {
            Fecha otraFecha = (Fecha) otroObjeto;
            iguales = this.compareTo(otraFecha) == 0;
        }
        
        return iguales;
    }
    
    // Main 
    public static void main(String[] args) 
    {
        Fecha hoy = new Fecha();
        System.out.println(hoy + " cuyo mes tiene " + hoy.diasMes() + " días.");
        
        Fecha octubre7 = new Fecha(7);
        System.out.println(octubre7);
        
        Fecha octubre10 = new Fecha(10, 10);
        System.out.println(octubre10);
        
        Fecha octubre10Del2005 = new Fecha(10, 10, 2005);
        System.out.println(octubre10Del2005);

        List<Fecha> fechas = new ArrayList<>();
        fechas.add(octubre7);
        fechas.add(octubre10);
        fechas.add(octubre10Del2005);
        System.out.println("Fechas desordenadas: " + fechas);
        
        // Para ordenar las fechas usar el método sort
        Collections.sort(fechas);
        System.out.println("Fechas ordenadas: " + fechas);
    }
}