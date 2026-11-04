"""Exception types for Caro game validation errors."""

class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This occurs when:
    - The move is out-of-bounds
    - The cell is already occupied

    Message must be informative but tests rely only on type.
    """


class GameOverError(Exception):
    """Raised when attempting to move after the game has ended.

    This occurs when:
    - The game has already been won
    - The game has ended in a draw

    Tests rely on type only.
    """