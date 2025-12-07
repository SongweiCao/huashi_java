package study;

public class TestStudy {
    public static void main(String[] args) {
        Fraction fr1 = new Fraction(3, 6);
        Fraction fr2 = new Fraction(2, 5);
        System.out.println("fr1: "+fr1);
        System.out.println("fr2: "+fr2);
        System.out.println(fr1 +" + " + fr2 + "= " + fr1.add(fr2));
        System.out.println(fr1 +" - " + fr2 + "= " + fr1.subtract(fr2));
        System.out.println(fr1 +" * " + fr2 + "= " + fr1.multiply(fr2));
        System.out.println(fr1 +" / " + fr2 + "= " + fr1.divide(fr2));
    }
}

