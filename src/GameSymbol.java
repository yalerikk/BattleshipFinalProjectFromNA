public enum GameSymbol {
    WATER("🌊"),     // Дефолтная клетка
    SHIP("🚢"),      // Символ корабля
    HIT("🔥"),       // Попадание
    MISS("❌"),      // Промах
    ANCHOR("⚓");     // Якорь = ореол

    private final String symbol;

    GameSymbol(String symbol) {
        this.symbol = symbol;
    }

    public String getSymbol() {
        return symbol;
    }
}