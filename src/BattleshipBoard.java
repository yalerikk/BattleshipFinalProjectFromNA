public class BattleshipBoard {
    private GameSymbol[][] battleshipBoard;
    private int size;

    public BattleshipBoard(int size) {
        this.size = size;
        this.battleshipBoard = new GameSymbol[size][size];
        initializeBoard();
    }

    private void initializeBoard() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                battleshipBoard[i][j] = GameSymbol.WATER; // Заполняем поле водой
            }
        }
    }

    public void print() {
        for (GameSymbol[] gameSymbols : battleshipBoard) {
            for (int j = 0; j < size; j++) {
                System.out.print(gameSymbols[j].getSymbol());
            }
            System.out.println();
        }
    }
}
