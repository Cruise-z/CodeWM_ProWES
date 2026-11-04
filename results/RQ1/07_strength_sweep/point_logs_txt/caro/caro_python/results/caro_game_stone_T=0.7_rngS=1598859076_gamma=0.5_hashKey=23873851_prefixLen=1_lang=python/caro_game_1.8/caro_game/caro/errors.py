"""Exception types for Caro game logic.

This module defines the custom exception types used by the Caro game
implementation. These exceptions are raised when move validation fails
or when attempting to make moves on a completed game.
"""

from typing import Optional


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This exception is raised when a move violates game rules such as:
    - attempting to place a stone outside the board boundaries
    - attempting to place a stone on an already occupied cell

    The message should be informative but tests rely only on the exception type.
    """

    def __init__(self, message: str = "Invalid move"):
        """Initialize the InvalidMoveError with an optional message."""
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to move after the game has ended.

    This exception is raised when a player attempts to make a move
    after the game has already concluded with a win or draw.
    Tests rely on the exception type, not the message.
    """

    def __init__(self, message: str = "Game is over"):
        """Initialize the GameOverError with an optional message."""
        self.message = message
        super().__init__(self.message)