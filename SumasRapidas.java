import java.util.*;

class Player {
    String name;
    int score;

    public Player(String name, int score) {
        this.name = name;
        this.score = score;
    }
}

class Node {
    Player data;
    Node prev;
    Node next;

    public Node(Player data) {
        this.data = data;
    }
}

class DoublyLinkedList {
    private Node head;
    private int size;

    public void add(Player player) {
        Node newNode = new Node(player);

        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            Node prev = null;

            while (current != null && current.data.score >= player.score) {
                prev = current;
                current = current.next;
            }

            if (prev == null) {
                newNode.next = head;
                head.prev = newNode;
                head = newNode;
            } else {
                newNode.next = current;
                newNode.prev = prev;
                prev.next = newNode;
                if (current != null) {
                    current.prev = newNode;
                }
            }
        }

        size++;

        if (size > 5) {
            removeLast();
        }
    }

    private void removeLast() {
        if (head == null) return;
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        if (current.prev != null) {
            current.prev.next = null;
        }
        size--;
    }

    public void printRanking() {
        System.out.println(" Ranking - Top 5 Jugadores:");
        Node current = head;
        int position = 1;
        while (current != null) {
            System.out.println(position + ". " + current.data.name + " - " + current.data.score + " puntos");
            current = current.next;
            position++;
        }
    }
}

public class SumasRapidasSinTiempo {
    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();
    static DoublyLinkedList ranking = new DoublyLinkedList();

    public static void main(String[] args) {
        while (true) {
            System.out.print(" Ingresa tu nombre de usuario: ");
            String name = scanner.nextLine();
            int score = startGame(name);
            ranking.add(new Player(name, score));
            ranking.printRanking();

            System.out.print("\n¿Quieres jugar otra vez? (s/n): ");
            String again = scanner.nextLine().trim().toLowerCase();
            if (!again.equals("s")) {
                System.out.println(" ¡Gracias por jugar!");
                break;
            }
        }
    }

    public static int startGame(String name) {
        int score = 0;
        int timeLimit = 10; // Simulado en texto
        int level = 1;

        System.out.println(" ¡Comienza el juego, " + name + "!");

        while (true) {
            System.out.println(" Nivel " + level + " - Resuelve 5 sumas. (Tiempo estimado: " + timeLimit + " segundos por suma)");

            for (int i = 0; i < 5; i++) {
                int a = random.nextInt(100);
                int b = random.nextInt(100);
                int correctAnswer = a + b;

                System.out.print(" ¿Cuánto es " + a + " + " + b + "? Respuesta: ");

                String input = scanner.nextLine().trim();

                int answer;
                try {
                    answer = Integer.parseInt(input);
                } catch (Exception e) {
                    System.out.println(" Entrada inválida. Fin del juego.");
                    return score;
                }

                if (answer == correctAnswer) {
                    score += 100;
                    System.out.println(" ¡Correcto! Puntos: " + score);
                } else {
                    System.out.println(" Incorrecto. La respuesta era " + correctAnswer + ".");
                    return score;
                }
            }

            level++;
            timeLimit = Math.max(2, timeLimit - 2); // Solo informativo
        }
    }
}
