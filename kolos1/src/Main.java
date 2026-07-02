import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Plik testowy pokazujący użycie wszystkich najważniejszych kroków.
public class Main {

    public static void main(String[] args) {

        // KROK 9
        // Tworzymy drzewa z plików CSV.
        Tree simple = Tree.fromCsvFile("simple.csv");
        Tree willow = Tree.fromCsvFile("willow.csv");
        Tree oak = Tree.fromCsvFile("oak.csv");
        Tree spruce = Tree.fromCsvFile("spruce.csv");

        // KROK 12
        // Lista drzew i sortowanie od najniższego do najwyższego.
        List<Tree> trees = new ArrayList<>();
        trees.add(simple);
        trees.add(willow);
        trees.add(oak);
        trees.add(spruce);

        Collections.sort(trees);

        System.out.println("Trees sorted by height:");
        for (Tree tree : trees) {
            System.out.println(tree.height());
        }

        // KROK 13
        // Zapis drzewa do SVG bez wyróżniania.
        simple.toSvgFile("simple_result.svg", 900, 700);

        // KROK 14
        // Wyróżnienie młodych gałęzi za pomocą metody isYoung().
        spruce.toSvgFile(
                "spruce_young_result.svg",
                1200,
                900,
                Branch::isYoung
        );

        // KROK 15
        // Lambda: zielone są gałęzie, których końce są na lewo od początku drzewa.
        oak.toSvgFile(
                "oak_left_result.svg",
                1200,
                900,
                branch -> branch.endPosition().x() < 0
        );

        willow.toSvgFile(
                "willow_left_result.svg",
                900,
                700,
                branch -> branch.endPosition().x() < 0
        );
    }
}
