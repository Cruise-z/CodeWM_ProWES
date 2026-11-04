"""Exception definitions for the Caro game."""

from typing import NoReturn


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This occurs when:
    - The move is out of bounds
    - The cell is already occupied

    The game state remains unchanged when this exception is raised.
    """

    def __init__(self, message: str = "Invalid move") -> None:
        """Initialize the exception with an optional message."""
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This occurs when:
    - The game is already won (X_WON or O_WON)
    - The game is a draw (DRAW)

    No further moves can be made after the game ends.
    """

    def __init__(self, message: str = "Game is over") -> None:
        """Initialize the exception with an optional message."""
        self.message = message
        super().__init__(self.message)