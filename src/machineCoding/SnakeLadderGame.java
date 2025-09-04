package machineCoding;

import java.util.*;

class Board {
    int size;
    Map<Integer, Integer> snakes;
    Map<Integer, Integer> ladders;

    Board(int size) {
        this.size = size;
        snakes = Map.of(17, 7, 54, 34, 62, 19, 98, 79);
        ladders = Map.of(3, 22, 5, 8, 11, 26, 20, 29);
    }

    int getNextPosition(int current, int roll) {
        int next = current + roll;
        if (snakes.containsKey(next)) return snakes.get(next);
        if (ladders.containsKey(next)) return ladders.get(next);
        return next;
    }
}

class Player {
    String name;
    int position = 0;

    Player(String name) {
        this.name = name;
    }
}

public class SnakeLadderGame  {
    public static void main(String[] args) throws Exception {
        Board board = new Board(100);
        Queue<Player> players = new LinkedList<>();
        players.add(new Player("Alice"));
        players.add(new Player("Bob"));

        Random rand = new Random();
        while (true) {
            Player current = players.poll();
            int roll = rand.nextInt(6) + 1;
            int next = board.getNextPosition(current.position, roll);
            if (next <= 100) current.position = next;
            System.out.println(current.name + " rolled " + roll + " to " + current.position);
            if (current.position == 100) {
                System.out.println(current.name + " wins!");
                break;
            }
            players.add(current);
        }
    }
}
