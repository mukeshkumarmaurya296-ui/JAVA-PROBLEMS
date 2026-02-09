interface Playable {
    void play();
}

class Piano implements Playable {
    public void play() {
        System.out.println("Playing Piano");
    }
}

class Guitar implements Playable {
    public void play() {
        System.out.println("Playing Guitar");
    }
}

public class music{
    public static void main(String[] args) {
        Playable p1 = new Piano();
        Playable p2 = new Guitar();

        p1.play();
        p2.play();
    }
}