"""Custom exception classes for Caro game errors."""

class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This occurs when:
    - The position is out of bounds
    - The cell is already occupied
    """
    pass


class GameOverError(Exception):
    """Raised when attempting to move after the game has ended.

    This occurs when trying to make a move after a player has won
    or the game has ended in a draw.
    """
    pass