"""Domain-specific exceptions for Caro game logic.

This module defines custom exceptions that are raised during gameplay
to indicate invalid operations or end-of-game conditions.
"""

from typing import Any


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is in progress.

    This occurs when:
    - The move coordinates are out of the board boundaries.
    - The target cell is already occupied.
    """

    def __init__(self, message: str = "Invalid move") -> None:
        """Initialize InvalidMoveError with optional message."""
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This happens when trying to make a move when the status is not
    Status.IN_PROGRESS.
    """

    def __init__(self, message: str = "Cannot move: game is over") -> None:
        """Initialize GameOverError with optional message."""
        self.message = message
        super().__init__(self.message)