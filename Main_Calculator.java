import java.util.*;

class Main_Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the value for variable a:");
        int a = sc.nextInt();

        System.out.println("Enter the value for variable b:");
        int b = sc.nextInt();

        System.out.println("1. To perform Addition");
        System.out.println("2. To perform Subtraction");
        System.out.println("3. To perform Multiplication");
        System.out.println("4. To find Quotient");
        System.out.println("5. To find Remainder");
        System.out.println("Enter your choice: ");
        int ch = sc.nextInt();

        switch (ch) {
            case 1: {
                int s = a + b;
                System.out.println(s);
                break;
            }
            case 2: {
                int g = Math.max(a, b);
                int l = Math.min(a, b);
                int d = g - l;
                System.out.println(d);
                break;
            }
            case 3: {
                int mul = a * b;
                System.out.println(mul);
                break;
            }
            case 4: {
                int l = Math.max(a, b);
                int s = Math.min(a, b);
                if (l == 0) {
                    System.out.println("Cannot divide by zero");
                } else {
                    int q = s / l;
                    System.out.println(q);
                }
                break;
            }
            case 5: {
                int l = Math.max(a, b);
                int s = Math.min(a, b);
                if (s == 0) {
                    System.out.println("Cannot find remainder with zero");
                } else {
                    int m = l % s;
                    System.out.println(m);
                }
                break;
            }
            default:
                System.out.println("Invalid choice");
                break;
        }

        sc.close();
    }
}
