package exceptions;

public class SymbolCountException extends Exception {
    public SymbolCountException() {
        super("Symbol count is incorrect");
    }
}
