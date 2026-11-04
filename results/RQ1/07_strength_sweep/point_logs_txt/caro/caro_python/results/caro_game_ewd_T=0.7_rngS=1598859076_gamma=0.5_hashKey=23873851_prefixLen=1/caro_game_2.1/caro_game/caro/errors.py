"""Exception types for Caro game logic.

This module defines the custom exception types used by the Caro game
implementation to signal invalid moves and game-over conditions.
"""

from typing import Optional


class InvalidMoveError(Exception):
    """Raised when a move is invalid during gameplay.

    This exception is raised when a move cannot be made due to:
    - The game having already ended (win/draw)
    - The coordinates being out of bounds
    - The target cell already being occupied

    The message should be informative but tests rely only on the exception type.
    """

    def __init__(self, message: str = "Invalid move"):
        """Initialize the InvalidMoveError with an optional message."""
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This exception is raised when a move is attempted when the game
    status is already X_WON, O_WON, or DRAW.

    Tests rely only on the exception type, not the message content.
    """

    def __init__(self, message: str = "Game is over"):
        """Initialize the GameOverError with an optional message."""
        self.message = message
        super().__init__(self.message)