"""Exception types for Caro game validation and state management."""

class InvalidMoveError(Exception):
    """Raised when a move is invalid during an IN_PROGRESS game.

    This includes moves that are out-of-bounds or attempt to occupy an already
    filled cell.
    """

class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This occurs when trying to move after a win or draw has been declared.
    """