package study;

public class Fraction {
    private int number;
    private int denom;

    public Fraction() {
        this.number = 0;
        this.denom = 0;
    }

    public Fraction(int number) {
        this.number = number;
        this.denom = 1;
    }

    public Fraction(int number, int denom) {
        this.number = number;
        this.denom = denom;
        normalize();
    }

    public int getNumber() {
        return this.number;
    }

    public int getDenom() {
        return this.denom;
    }

    public Fraction add(Fraction fr) {
        Fraction temp = new Fraction();
        temp.number = this.number * fr.denom + this.denom * fr.number;
        temp.denom = this.denom * fr.denom;
        temp.normalize();
        return temp;
    }

    public Fraction subtract(Fraction fr) {
        Fraction temp = new Fraction();
        temp.number = this.number * fr.denom - this.denom * fr.number;
        temp.denom = this.denom * fr.denom;
        temp.normalize();
        return temp;
    }

    public Fraction multiply(Fraction fr) {
        Fraction temp = new Fraction();
        temp.number = this.number * fr.number;
        temp.denom = this.denom * fr.denom;
        temp.normalize();
        return temp;
    }

    public Fraction divide(Fraction fr) {
        Fraction temp = new Fraction();
        temp.number = this.number * fr.denom;
        temp.denom = this.denom * fr.number;
        temp.normalize();
        return temp;
    }

    private int gcd(int abs1, int abs2) {
        int gcd = 1;
        for (int i = 1; i <= abs1 && i <= abs2; i++) {
            if (abs1 % i == 0 && abs2 % i == 0) {
                gcd = i;
            }
        }
        return gcd;
    }

    private void normalize() {
        if (denom == 0) {
            throw new RuntimeException("分数分母不能为0");
        }
        // 改变分子的正负号
        if (denom < 0) {
            number = -number;
            denom = -denom;
        }

        // 使用最大公约数整除分子和分母
        int divisor = gcd(Math.abs(denom), Math.abs(number));
        number = number / divisor;
        denom = denom / divisor;
    }

    @Override
    public String toString() {
        String s = "";
        if (denom == 1 || number == 0) {
            return s + number;
        } else {
            return s + number + "/" + denom;
        }
    }
}
