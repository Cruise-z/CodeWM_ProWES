"""Exception types for Caro game errors."""

class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is in progress.

    This occurs when:
    - The move is out of bounds
    - The target cell is already occupied

    Message must be informative but tests rely only on type.
    """


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This occurs when:
    - The game is already won
    - The game is already drawn

    Tests rely on type only.
    """