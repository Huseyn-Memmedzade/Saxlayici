package arraylist;

public class Main21 {

    public static void main(String[] args) {


        Anbar<String> anbar = new Anbar<>();
        anbar.saxla("Alma");
        System.out.println("Mehsulun Tipi : " + anbar.oxu());


        Anbar<Double> anbar2 = new Anbar<>();
        anbar2.saxla(2.5);
        System.out.println("Mehsulun Qiymeti : " + anbar2.oxu() + " Azn ");


    }


}
