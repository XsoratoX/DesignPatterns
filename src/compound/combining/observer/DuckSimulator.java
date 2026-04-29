package compound.combining.observer;

public class DuckSimulator {
    public static void main(String[] args) {
        DuckSimulator simulator = new DuckSimulator();
        AbstractDuckFactory duckFactory = new CountingDuckFactory();

        simulator.simulate(duckFactory);
    }

    private void simulate(AbstractDuckFactory duckFactory) {
        Quackable redheadDuck = duckFactory.createRedheadDuck();
        Quackable duckCall = duckFactory.createDuckCall();
        Quackable rubberDuck = duckFactory.createRubberDuck();
        Quackable gooseDuck = new GooseAdapter(new Goose());

        Flock flockOfDucks = new Flock();

        flockOfDucks.add(redheadDuck);
        flockOfDucks.add(duckCall);
        flockOfDucks.add(rubberDuck);
        flockOfDucks.add(gooseDuck);

        Flock flockOfMallards = new Flock();

        Quackable mallardOne = duckFactory.createMallardDuck();
        Quackable mallarTwo = duckFactory.createMallardDuck();
        Quackable mallarThree = duckFactory.createMallardDuck();
        Quackable mallarFour = duckFactory.createMallardDuck();

        flockOfMallards.add(mallardOne);
        flockOfMallards.add(mallarTwo);
        flockOfMallards.add(mallarThree);
        flockOfMallards.add(mallarFour);

        flockOfDucks.add(flockOfMallards);

        System.out.println("\nカモシミュレータ：オブザーバ付き");

        Quackologist quackologist = new Quackologist();
        flockOfDucks.registerObserver(quackologist);

        simulate(flockOfDucks);

        System.out.println("\nカモが鳴いた回数：" + QuackCounter.getQuacks() + "回");
    }

    private void simulate(Quackable duck) {
        duck.quack();
    }
}
