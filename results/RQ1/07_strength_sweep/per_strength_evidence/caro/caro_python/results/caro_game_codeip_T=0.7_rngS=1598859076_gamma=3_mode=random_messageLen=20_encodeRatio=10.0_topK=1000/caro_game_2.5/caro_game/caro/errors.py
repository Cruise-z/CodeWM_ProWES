"""Exception types for Caro game validation errors."""

class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This occurs when:
    - The move is out-of-bounds
    - The cell is already occupied

    The message should be informative but tests rely only on the exception type.
    """


class GameOverError(Exception):
    """Raised when attempting to move after the game has ended.

    This occurs when trying to make a move after a win or draw has been detected.
    Tests rely on the exception type.
    """