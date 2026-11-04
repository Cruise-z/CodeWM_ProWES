"""Exception types for Caro game logic."""

from typing import NoReturn


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This occurs when:
    - The move is out-of-bounds
    - The target cell is already occupied

    The message must be informative but tests rely only on type.
    """

    def __init__(self, message: str = "Invalid move"):
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to move after the game has ended.

    This occurs when trying to make a move when the game status is
    X_WON, O_WON, or DRAW.

    Tests rely on type.
    """

    def __init__(self, message: str = "Game is over"):
        self.message = message
        super().__init__(self.message)