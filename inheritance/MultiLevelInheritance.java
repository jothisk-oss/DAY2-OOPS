
package inheritance;

class A {
    int num1;

    int add(int a, int b) {
        return a + b;
    }
}

class B extends A {
    int num2;

    int mul(int a, int b) {
        return a * b;
    }
}

class C extends B {
    int num3;

    int div(int a, int b) {
        return a / b;
    }

    void cal() {
        super.num1 = 10;
        super.num2 = 20;

        System.out.println("Addition " + super.add(num1, num2));
        System.out.println("Division " + super.mul(num1, num2));
    }
}

public class MultiLevelInheritance {
    public static void main(String[] args) {
        C obj = new C();
        obj.cal();
    }
}

