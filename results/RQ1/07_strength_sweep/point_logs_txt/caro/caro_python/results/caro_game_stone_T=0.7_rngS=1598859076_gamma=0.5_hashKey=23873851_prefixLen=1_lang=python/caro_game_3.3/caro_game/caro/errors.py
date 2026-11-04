"""Exception types for Caro game logic.

This module defines the custom exception classes used throughout the Caro game
implementation to signal invalid moves and game-over conditions.
"""

from typing import Optional


class InvalidMoveError(Exception):
    """Raised when a move is invalid during gameplay.

    This exception is thrown when a player attempts to make a move that violates
    the game's rules while the game is still in progress. This includes moves that
    are out-of-bounds or attempt to occupy a cell that is already filled.
    """

    def __init__(self, message: str = "Invalid move"):
        """Initialize the InvalidMoveError with an optional message.

        Args:
            message: An optional descriptive message for the error.
        """
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This exception is thrown when a player tries to make a move after the game
    has already concluded, whether due to a win or a draw.
    """

    def __init__(self, message: str = "Game is over"):
        """Initialize the GameOverError with an optional message.

        Args:
            message: An optional descriptive message for the error.
        """
        self.message = message
        super().__init__(self.message)