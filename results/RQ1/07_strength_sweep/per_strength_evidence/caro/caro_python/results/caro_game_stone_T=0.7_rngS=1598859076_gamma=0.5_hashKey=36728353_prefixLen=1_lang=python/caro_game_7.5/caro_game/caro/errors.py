"""Domain-specific exceptions for Caro game logic.

This module defines custom exceptions that are raised during gameplay
to indicate invalid operations or game-end conditions.
"""

from typing import Any


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is in progress.

    This occurs when:
    - The move coordinates are out of the board boundaries.
    - The target cell is already occupied.
    """

    def __init__(self, message: str = "Invalid move"):
        """Initialize the exception with an optional error message."""
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This happens when trying to make a move after a win or draw has occurred.
    """

    def __init__(self, message: str = "Cannot make a move: game is over"):
        """Initialize the exception with an optional error message."""
        self.message = message
        super().__init__(self.message)