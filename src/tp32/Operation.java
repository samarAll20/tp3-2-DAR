package tp32;

import java.io.Serializable;

public class Operation implements Serializable {
    private double op1, op2;
    private char operator; // + - * /

    public Operation(double op1, double op2, char operator) {
        this.op1 = op1;
        this.op2 = op2;
        this.operator = operator;
    }

    public double calculer() {
        switch (operator) {
            case '+': return op1 + op2;
            case '-': return op1 - op2;
            case '*': return op1 * op2;
            case '/': return op2 != 0 ? op1 / op2 : Double.NaN;
            default: return 0;
        }
    }
    public String toString() {
        return op1 + " " + operator + " " + op2;
    }
}
