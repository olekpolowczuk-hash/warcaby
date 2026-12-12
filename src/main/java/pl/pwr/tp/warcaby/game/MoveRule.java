package pl.pwr.tp.warcaby.game;

public interface MoveRule {
    boolean canApply(Board board, Color player, Move move);

    void apply(Board board, Move move);
}