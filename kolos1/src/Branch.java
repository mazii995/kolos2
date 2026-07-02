import java.util.ArrayList;
import java.util.List;

// KROK 4-7 oraz 10-11
// Branch reprezentuje jedną gałąź drzewa.
public class Branch {

    // KROK 4
    // direction mówi, w którą stronę i jak daleko rośnie gałąź.
    private final Vec2 direction;

    // thickness to grubość gałęzi.
    private final double thickness;

    // KROK 5
    // parent = gałąź, z której wyrasta ta gałąź.
    // Dla pnia drzewa parent będzie null.
    private Branch parent;

    // KROK 5
    // t mówi, z którego punktu rodzica wyrasta ta gałąź.
    // 1.0 oznacza koniec rodzica, 0.5 oznacza środek.
    private double tOnParent;

    // KROK 5
    // Lista bezpośrednich dzieci tej gałęzi.
    private final List<Branch> children = new ArrayList<>();

    // KROK 4
    // Konstruktor dostaje długość, kąt i grubość.
    public Branch(double length, double angleDegrees, double thickness) {
        this.direction = Vec2.fromPolar(length, angleDegrees);
        this.thickness = thickness;
    }

    // KROK 4
    // Publiczne akcesory do pól direction i thickness.
    public Vec2 direction() {
        return direction;
    }

    public double thickness() {
        return thickness;
    }

    public Branch parent() {
        return parent;
    }

    public double tOnParent() {
        return tOnParent;
    }

    public List<Branch> children() {
        return children;
    }

    // KROK 5 + KROK 6
    // grow() dodaje dziecko do rodzica.
    public void grow(double t, Branch child) throws BranchThicknessException {

        // KROK 6
        // Nie wolno dodać gałęzi grubszej niż rodzic.
        if (child.thickness > this.thickness) {
            throw new BranchThicknessException(
                    "Child branch is thicker than parent branch."
            );
        }

        // Zapamiętujemy zależności: kto jest rodzicem i gdzie wyrasta dziecko.
        child.parent = this;
        child.tOnParent = t;

        // Dodajemy dziecko do listy dzieci rodzica.
        this.children.add(child);
    }

    // KROK 7
    // Młoda gałąź: nie ma dzieci albo jej dzieci nie mają własnych dzieci.
    public boolean isYoung() {

        if (children.isEmpty()) {
            return true;
        }

        for (Branch child : children) {
            if (!child.children.isEmpty()) {
                return false;
            }
        }

        return true;
    }

    // KROK 10
    // flatten() zwraca bieżącą gałąź oraz wszystkich jej potomków.
    protected List<Branch> flatten() {
        List<Branch> result = new ArrayList<>();

        result.add(this);

        for (Branch child : children) {
            result.addAll(child.flatten());
        }

        return result;
    }

    // KROK 11
    // Zwraca pozycję początku tej gałęzi względem początku całego drzewa.
    public Vec2 absolutePosition() {

        // Pień nie ma rodzica, więc zaczyna się w (0, 0).
        if (parent == null) {
            return new Vec2(0, 0);
        }

        // Początek dziecka = pozycja rodzica + punkt na rodzicu: parent.direction * t.
        return parent.absolutePosition()
                .add(parent.direction.mul(tOnParent));
    }

    // Pomocniczo: koniec gałęzi = jej początek + jej direction.
    public Vec2 endPosition() {
        return absolutePosition().add(direction);
    }
}
