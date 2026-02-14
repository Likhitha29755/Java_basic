package abc;

public class Avengers {
    void team() {
        System.out.println("Avengers");
    }
}
class IronMan extends Avengers {
    void hero() {
        System.out.println("Iron Man");
    }
}
class CaptainAmerica extends Avengers {
    void hero() {
        System.out.println("Captain America");
    }
}
class HeirarchicalDemo {
    public static void main(String[] args) {
        IronMan ob1 = new IronMan();
        ob1.team();
        ob1.hero();
        CaptainAmerica ob2 = new CaptainAmerica();
        ob2.team();
        ob2.hero();
    }
}
