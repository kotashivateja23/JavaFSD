class NestedIfElse {
    public static void main(String[] args) {

        int m = 50;

        if (m >= 40) {

            if (m >= 90) {
                System.out.println("A+");
            } else {
                System.out.println("Pass");
            }

        } else {
            System.out.println("Fail");
        }
    }
}