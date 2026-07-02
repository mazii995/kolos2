// KROK 1-3
// Klasa Vec2 reprezentuje wektor 2D, czyli punkt/kierunek opisany przez x i y.
public class Vec2 {

    // protected = widoczne w tej klasie i klasach dziedziczących.
    // double = liczba zmiennoprzecinkowa, potrzebna do cos/sin.
    protected double x;
    protected double y;

    // KROK 1
    // Konstruktor bezargumentowy tworzy wektor (0, 0).
    public Vec2() {
        this.x = 0;
        this.y = 0;
    }

    // KROK 1
    // Konstruktor z parametrami ustawia konkretne współrzędne.
    public Vec2(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Akcesory, żeby inne klasy mogły odczytać x i y.
    public double x() {
        return x;
    }

    public double y() {
        return y;
    }

    // KROK 2
    // Metoda statyczna tworzy wektor z promienia i kąta.
    // Math.sin i Math.cos wymagają radianów, więc stopnie zamieniamy przez toRadians.
    public static Vec2 fromPolar(double r, double angleDegrees) {
        double radians = Math.toRadians(angleDegrees);

        double x = r * Math.cos(radians);
        double y = r * Math.sin(radians);

        return new Vec2(x, y);
    }

    // KROK 3
    // Dodawanie wektorów: (x1, y1) + (x2, y2).
    public Vec2 add(Vec2 other) {
        return new Vec2(
                this.x + other.x,
                this.y + other.y
        );
    }

    // KROK 3
    // Mnożenie przez skalar: wydłuża albo skraca wektor.
    public Vec2 mul(double scalar) {
        return new Vec2(
                this.x * scalar,
                this.y * scalar
        );
    }

    @Override
    public String toString() {
        return "Vec2{x=" + x + ", y=" + y + "}";
    }
}
