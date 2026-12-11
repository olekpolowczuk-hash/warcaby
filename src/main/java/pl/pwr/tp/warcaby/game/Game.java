package pl.pwr.tp.warcaby.game;

public interface Game {
    MoveResult move(Color player, Move move);

    Color getCurrentPlayer();

    Piece getPiece(int column, int row);
}