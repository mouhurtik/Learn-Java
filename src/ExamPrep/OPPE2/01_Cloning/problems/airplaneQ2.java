import java.util.Scanner;

class Airplane implements Cloneable {
    private String company;
    private String model;
    private Engine eng;

    public Airplane(String c, String m, Engine e) {
        company = c;
        model = m;
        eng = e;
    }

    public String toString() {
        return company + ": " + model + eng;
    }

    public void setEngine(String n, int num) {
        eng.setName(n);
        eng.setNumEngines(num);
    }

    public void setModel(String m) {
        model = m;
    }

    // ✅ Deep clone
    public Airplane clone() throws CloneNotSupportedException {
        Airplane copy = (Airplane) super.clone(); // Shallow copy
        copy.eng = eng.clone(); // Deep clone of Engine
        return copy;
    }
}

class Engine implements Cloneable {
    private String name;
    private int numEngines;

    public Engine(String n, int num) {
        name = n;
        numEngines = num;
    }

    public void setName(String n) {
        name = n;
    }

    public void setNumEngines(int n) {
        numEngines = n;
    }

    public String toString() {
        return "[" + name + ", " + numEngines + "]";
    }

    // ✅ Deep clone for Engine
    public Engine clone() throws CloneNotSupportedException {
        return (Engine) super.clone(); // Strings and ints are immutable / primitives
    }
}

public class AirplaneCloneTest {
    public static void main(String[] args) throws CloneNotSupportedException {
        Scanner sc = new Scanner(System.in);

        // Create object a1
        Airplane a1 = new Airplane(
            sc.nextLine(),     // company
            sc.next(),         // model
            new Engine(sc.next(), sc.nextInt()) // engine name, number
        );

        // Clone a1 to a2
        Airplane a2 = a1.clone();

        sc.nextLine(); // consume newline
        a2.setModel(sc.next());               // update model of a2
        a2.setEngine(sc.next(), sc.nextInt()); // update engine of a2

        System.out.println(a1); // a1 should be unchanged
        System.out.println(a2); // a2 reflects new model and engine

        sc.close();
    }
}