"""Exception types for Caro game logic.

This module defines the custom exception classes used throughout the Caro game
implementation to signal invalid moves and game-over conditions.
"""

from typing import Optional


class InvalidMoveError(Exception):
    """Raised when a move is invalid during gameplay.

    This exception is raised when a move cannot be made due to:
    - The game already being over (win/draw)
    - The coordinates being outside the board boundaries
    - The target cell already being occupied

    Attributes:
        message (str): A human-readable description of the error.
    """

    def __init__(self, message: str = "Invalid move"):
        """Initialize the InvalidMoveError with an optional message.

        Args:
            message: An optional custom error message.
        """
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This exception is raised when trying to call move() on a CaroGame that
    has already reached a terminal status (X_WON, O_WON, or DRAW).

    Attributes:
        message (str): A human-readable description of the error.
    """

    def __init__(self, message: str = "Game is over"):
        """Initialize the GameOverError with an optional message.

        Args:
            message: An optional custom error message.
        """
        self.message = message
        super().__init__(self.message)