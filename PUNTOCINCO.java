import java.util.Scanner;
public class PUNTOCINCO {
    public static void main(String[] args) {
        System.out.println("Ingrese el nombre del operador");
        Scanner sc=new Scanner(System.in);
        String ope=sc.nextLine();
        System.out.println("Ingrese el tipo de combustible deseado");
        Scanner sc2=new Scanner(System.in);
        char tip=sc2.next().charAt(0);
        System.out.println("Ingrese la cantidad de galones tanqueados");
        Scanner sc3=new Scanner(System.in);
        float gal=sc3.nextFloat();
        System.out.println("Ingrese el precio por galon");
        Scanner sc4=new Scanner(System.in);
        float pregal=sc4.nextFloat();
        double Subtotal=gal*pregal;
        double IVA=Subtotal*0.19;
        double Tot=Subtotal+IVA;
        double Prom=Tot/gal;
        System.out.println("Operador: "+ope+"\n"+
                           "Tipo de combustible: "+tip+"\n"+
                           "Cantidad de galones: "+gal+"\n"+
                           "Precio por galon: $"+pregal+"\n"+
                           "Subtotal: $"+Subtotal+"\n"+
                           "IVA: $"+IVA+"\n"+
                           "Total a pagar: $"+Tot+"\n"+
                           "Promedio de costo de galon con IVA: $"+Prom);
        sc.close();
        sc2.close();
        sc3.close();
        sc4.close();
    }
}
