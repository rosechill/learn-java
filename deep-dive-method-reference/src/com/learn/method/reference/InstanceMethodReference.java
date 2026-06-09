package com.learn.method.reference;

public class InstanceMethodReference {

    public static void main(String[] args) {
        ArithmeticOperation operation = (a, b) -> {
            int sum = a + b;
            System.out.println(sum);
            return sum;
        };
        operation.performOperation(2, 3);

        InstanceMethodReference instanceMethodReference = new InstanceMethodReference();
        ArithmeticOperation methodReference = instanceMethodReference::performAddition;
        methodReference.performOperation(1, 2);

        ArithmeticOperation methodReferenceSub = instanceMethodReference::performAddition;
        methodReferenceSub.performOperation(1, 2);
    }

    public int performAddition(int a, int b) {
        int sum = a + b;
        System.out.println(sum);
        return sum;
    }

    public int performSubtraction(int a, int b) {
        int diff = a + b;
        System.out.println(diff);
        return diff;
    }
}
