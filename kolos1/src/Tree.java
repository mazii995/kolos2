import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;

// KROK 8
// Tree dziedziczy po Branch, bo pień drzewa jest pierwszą gałęzią.
public class Tree extends Branch implements Comparable<Tree> {

    public Tree(double length, double angleDegrees, double thickness) {
        super(length, angleDegrees, thickness);
    }

    // KROK 9
    // Metoda wytwórcza: tworzy Tree z pliku CSV.
    public static Tree fromCsvFile(String path) {

        List<Branch> branchesByRow = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {

            // Pierwszy wiersz to nagłówek, więc go pomijamy.
            reader.readLine();

            String line;
            int rowNumber = 1;
            Tree tree = null;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                double length = Double.parseDouble(parts[0]);
                double angle = Double.parseDouble(parts[1]);
                double thickness = Double.parseDouble(parts[2]);

                if (rowNumber == 1) {
                    // Pierwszy wiersz opisuje pień, więc tworzymy Tree.
                    tree = new Tree(length, angle, thickness);
                    branchesByRow.add(tree);
                } else {
                    // Kolejne wiersze opisują zwykłe gałęzie.
                    int parentRow = Integer.parseInt(parts[3]);
                    double t = Double.parseDouble(parts[4]);

                    Branch parent = branchesByRow.get(parentRow - 1);
                    Branch child = new Branch(length, angle, thickness);

                    try {
                        parent.grow(t, child);
                    } catch (BranchThicknessException e) {
                        // KROK 6
                        // Tu przechwytujemy wyjątek, bo właśnie tutaj dodajemy gałąź do rodzica.
                        throw new RuntimeException("Wrong branch thickness in row " + rowNumber, e);
                    }

                    branchesByRow.add(child);
                }

                rowNumber++;
            }

            return tree;

        } catch (IOException e) {
            throw new RuntimeException("Cannot read CSV file: " + path, e);
        }
    }

    // KROK 10
    // W Branch flatten() jest protected, a w Tree robimy publiczną wersję.
    @Override
    public List<Branch> flatten() {
        return super.flatten();
    }

    // KROK 12
    // Wysokość drzewa = największa współrzędna y końca dowolnej gałęzi.
    public double height() {
        double max = 0;

        for (Branch branch : flatten()) {
            max = Math.max(max, branch.endPosition().y());
        }

        return max;
    }

    // KROK 12
    // Porównywanie drzew od najniższego do najwyższego.
    @Override
    public int compareTo(Tree other) {
        return Double.compare(this.height(), other.height());
    }

    // KROK 13
    // Wersja bez predykatu: wszystkie gałęzie są brązowe.
    public void toSvgFile(String path, int width, int height) {
        toSvgFile(path, width, height, branch -> false);
    }

    // KROK 14
    // Predykat decyduje, które gałęzie mają być zielone.
    public void toSvgFile(String path, int width, int height, Predicate<Branch> greenPredicate) {

        try (FileWriter writer = new FileWriter(path)) {

            writer.write(String.format(
                    "<svg width=\"%d\" height=\"%d\" xmlns=\"http://www.w3.org/2000/svg\">\n",
                    width,
                    height
            ));

            // Transformacja z polecenia: środek na dole, oś y do góry.
            writer.write(String.format(
                    "<g transform=\"scale(1 -1) translate(%d %d)\">\n",
                    width / 2,
                    -height
            ));

            for (Branch branch : flatten()) {

                Vec2 start = branch.absolutePosition();
                Vec2 end = branch.endPosition();

                String color = greenPredicate.test(branch)
                        ? "green"
                        : "brown";

                String svgLine = String.format(
                        Locale.ROOT,
                        "<line x1=\"%f\" y1=\"%f\" x2=\"%f\" y2=\"%f\" stroke=\"%s\" stroke-width=\"%f\" stroke-linecap=\"round\" />\n",
                        start.x(),
                        start.y(),
                        end.x(),
                        end.y(),
                        color,
                        branch.thickness()
                );

                writer.write(svgLine);
            }

            writer.write("</g>\n");
            writer.write("</svg>\n");

        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }
}
