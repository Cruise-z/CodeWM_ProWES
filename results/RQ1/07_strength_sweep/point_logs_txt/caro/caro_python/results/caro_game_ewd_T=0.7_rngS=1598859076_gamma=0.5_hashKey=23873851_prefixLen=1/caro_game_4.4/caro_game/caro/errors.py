"""Custom exceptions for the Caro game."""

class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This occurs when:
    - The move is out-of-bounds
    - The cell is already occupied
    """

class GameOverError(Exception):
    """Raised when attempting to move after the game has ended.

    This occurs when trying to make a move after the game is already over
    (either due to a win or a draw).
    """