"""Custom exceptions for the Caro game."""

class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This occurs when:
    - The move position is out-of-bounds.
    - The target cell is already occupied.

    The message must be informative but tests rely only on type.
    """


class GameOverError(Exception):
    """Raised when attempting to move after the game has ended.

    This occurs when trying to make a move while the game status
    is X_WON, O_WON, or DRAW.
    
    Tests rely on type.
    """