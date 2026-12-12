# Diagram klas: gra (iteracja 1)

```mermaid
classDiagram
    class Color {
        <<enumeration>>
        WHITE
        BLACK
    }
    class MoveResult {
        <<enumeration>>
        OK
        NOT_YOUR_TURN
        ILLEGAL_MOVE
    }
    class Move {
        <<record>>
        +int fromColumn
        +int fromRow
        +int toColumn
        +int toRow
    }
    class Piece {
        -Color color
        +getColor() Color
    }
    class Field {
        -int column
        -int row
        -Piece piece
        +isDark() boolean
        +isEmpty() boolean
        +getPiece() Piece
        +setPiece(Piece)
        +removePiece()
    }
    class Board {
        -Field[][] fields
        +Board()
        +getField(int, int) Field
        +isInside(int, int) boolean
        +movePiece(Move)
    }
    class Game {
        <<interface>>
        +move(Color, Move) MoveResult
        +getCurrentPlayer() Color
        +getPiece(int, int) Piece
    }
    class CheckersGame {
        -Board board
        -Color currentPlayer
        -List~MoveRule~ rules
    }
    class MoveRule {
        <<interface>>
        +canApply(Board, Color, Move) boolean
        +apply(Board, Move)
    }
    class SimpleMoveRule
    class CaptureRule

    Game <|.. CheckersGame
    MoveRule <|.. SimpleMoveRule
    MoveRule <|.. CaptureRule
    CheckersGame *-- "1" Board
    CheckersGame o-- "1..*" MoveRule
    Board *-- "64" Field
    Field o-- "0..1" Piece
    Piece --> Color
    MoveRule ..> Board : używa
    MoveRule ..> Move : używa
```