public class UC2 {
    private static int currentPlayer;
    private static char currentSymbol;

    public static void main(String[] args) {
        performToss();
        displayTossResult();
    }

    private static void performToss() {
        int toss = (int) (Math.random() * 2);
        currentPlayer = toss + 1;
        currentSymbol = (toss == 0) ? 'X' : 'O';
    }

    private static void displayTossResult() {
        System.out.println("=== Random Toss Result ===");
        System.out.println("Player " + currentPlayer + " starts first");
        System.out.println("Player " + currentPlayer + " has symbol: " + currentSymbol);
        
        char otherSymbol = (currentSymbol == 'X') ? 'O' : 'X';
        int otherPlayer = (currentPlayer == 1) ? 2 : 1;
        System.out.println("Player " + otherPlayer + " has symbol: " + otherSymbol);
    }

    public static int getCurrentPlayer() {
        return currentPlayer;
    }

    public static char getCurrentSymbol() {
        return currentSymbol;
    }
}
