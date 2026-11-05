"""Custom exception types for the Caro game.

This module defines the foundational exception types used to signal
invalid moves and attempts to make moves after the game has ended.
"""

from typing import Final


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This includes moves that are:
    - Out-of-bounds
    - Attempt to place on an occupied cell
    """

    def __init__(self, message: str = "Invalid move"):
        """Initialize the exception with an optional custom message."""
        self.message: Final[str] = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to move after the game has ended.

    This is triggered when trying to make a move in a game that has
    already concluded (with a win or a draw).
    """

    def __init__(self, message: str = "Cannot make a move in a completed game"):
        """Initialize the exception with an optional custom message."""
        self.message: Final[str] = message
        super().__init__(self.message)