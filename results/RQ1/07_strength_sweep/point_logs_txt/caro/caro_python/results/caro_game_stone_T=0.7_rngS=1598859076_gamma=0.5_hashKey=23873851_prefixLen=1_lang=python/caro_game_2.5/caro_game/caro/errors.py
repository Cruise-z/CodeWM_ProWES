"""Exception types for Caro game logic.

This module defines the custom exception classes used throughout the Caro game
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
        """Initialize the InvalidMoveError with an optional custom message."""
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This exception is raised when trying to call move() on a game that has
    already reached a terminal state (win or draw). Tests rely only on the
    exception type, not the message content.
    """

    def __init__(self, message: str = "Game is over"):
        """Initialize the GameOverError with an optional custom message."""
        self.message = message
        super().__init__(self.message)