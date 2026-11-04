"""Exception types for Caro game logic.

This module defines the custom exception classes used throughout the Caro game
implementation to signal invalid moves and game-over conditions.
"""

from typing import Optional


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This exception is thrown when a player attempts to make a move that:
    - Is out-of-bounds
    - Attempts to occupy a cell that is already filled

    The message should be informative but tests rely only on the exception type.
    """

    def __init__(self, message: str = "Invalid move"):
        """Initialize the exception with an optional message."""
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to move after the game has ended.

    This exception is thrown when a player attempts to make a move after the
    game has already ended (either by a win or a draw). It prevents further
    actions in a completed game.

    Tests rely only on the exception type.
    """

    def __init__(self, message: str = "Game is over"):
        """Initialize the exception with an optional message."""
        self.message = message
        super().__init__(self.message)