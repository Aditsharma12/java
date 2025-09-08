public class number {
    private double num;

    public number(double num) {
        this.num = num;
    }

    public boolean isZero() {
        return num == 0;
    }

    public boolean isPositive() {
        return num > 0;
    }

    public boolean isNegative() {
        return num < 0;
    }

    public boolean isOdd() {
        if (num % 1 != 0) return false; // not integer
        return ((int)num) % 2 != 0;
    }

    public boolean isEven() {
        if (num % 1 != 0) return false; // not integer
        return ((int)num) % 2 == 0;
    }

    public boolean isPrime() {
        if (num % 1 != 0 || num < 2) return false; // not integer or less than 2
        int n = (int)num;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public boolean isAmstrong() {
        if (num % 1 != 0 || num < 0) return false; // not integer or negative
        int n = (int)num;
        int temp = n, sum = 0, digits = String.valueOf(n).length();
        while (temp > 0) {
            int d = temp % 10;
            sum += Math.pow(d, digits);
            temp /= 10;
        }
        return sum == n;
    }

    public static void main(String[] args) {
        number n = new number(153);
        System.out.println("Name : Adit Sharma");
        System.out.println("Zero = " + n.isZero());
        System.out.println("Positive = " + n.isPositive());
        System.out.println("Negative = " + n.isNegative());
        System.out.println("Odd = " + n.isOdd());
        System.out.println("Even = " + n.isEven());
        System.out.println("Prime = " + n.isPrime());
        System.out.println("Amstrong = " + n.isAmstrong());
    }
}