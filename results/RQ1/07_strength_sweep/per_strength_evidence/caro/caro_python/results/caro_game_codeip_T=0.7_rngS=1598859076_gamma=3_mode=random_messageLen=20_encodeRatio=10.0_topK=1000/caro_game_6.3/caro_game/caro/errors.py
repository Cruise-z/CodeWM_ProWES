"""Custom exception types for the Caro game."""
from typing import Final


class InvalidMoveError(Exception):
    """Raised when a move is invalid during gameplay.

    This error is raised when a move is attempted that violates game
    rules (e.g., out-of-bounds or on an occupied cell) while the game
    is in progress. The error message may provide additional details,
    but tests rely primarily on the exception type for verification.

    Attributes:
        message: Informative message describing the invalid move.
    """

    def __init__(self, message: str = "Invalid move"):
        self.message: Final[str] = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This error prevents further actions on a completed game (either due
    to win or draw). It's raised prior to all other checks during move
    attempt when the game status is not IN_PROGRESS.

    Attributes:
        message: Informative message describing the game is over.
    """

    def __init__(self, message: str = "Game is already over"):
        self.message: Final[str] = message
        super().__init__(self.message)