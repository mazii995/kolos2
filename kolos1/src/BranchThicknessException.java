// KROK 6
// Własny wyjątek: rzucamy go, gdy dziecko jest grubsze niż rodzic.
public class BranchThicknessException extends Exception {

    public BranchThicknessException(String message) {
        super(message);
    }
}
