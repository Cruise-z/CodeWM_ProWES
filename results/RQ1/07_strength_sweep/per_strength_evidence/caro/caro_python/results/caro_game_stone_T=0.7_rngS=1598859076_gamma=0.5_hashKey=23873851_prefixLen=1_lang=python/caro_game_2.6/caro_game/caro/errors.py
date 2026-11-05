"""Exception types for Caro game logic.

This module defines the custom exception classes used throughout the Caro game
implementation to signal invalid moves and game-over conditions.
"""

from typing import Optional


class InvalidMoveError(Exception):
    """Raised when a move is invalid during gameplay.

    This exception is raised when a move cannot be made due to:
    - The game having already ended (win/draw)
    - The coordinates being outside the board boundaries
    - The target cell already being occupied

    Attributes:
        message (str): A human-readable description of the error.
    """

    def __init__(self, message: str = "Invalid move"):
        """Initialize the InvalidMoveError with an optional message.

        Args:
            message: Human-readable description of the error.
        """
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This exception is raised when a player tries to make a move after the
    game has already concluded (either by a win or a draw).

    Attributes:
        message (str): A human-readable description of the error.
    """

    def __init__(self, message: str = "Game is over"):
        """Initialize the GameOverError with an optional message.

        Args:
            message: Human-readable description of the error.
        """
        self.message = message
        super().__init__(self.message)