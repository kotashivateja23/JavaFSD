class ElseIfDemo {
    public static void main(String[] args) {

        int m = 80;

        if (m >= 90) {
            System.out.println("A+");
        } else if (m >= 80) {
            System.out.println("A");
        } else if (m >= 70) {
            System.out.println("B");
        } else if (m >= 60) {
            System.out.println("C");
        } else if (m >= 50) {
            System.out.println("D");
        } else if (m >= 40) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }
    }
}