package compound.combining.factory;

public class GooseFactory extends AbstractGooseFactory {
    public Goose createGoose() {
        return new Goose();
    }
}
