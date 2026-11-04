"""Domain-specific exceptions for Caro game logic.

This module defines custom exceptions that are raised when game logic
constraints are violated. These exceptions help distinguish game-related
failures from general program errors.
"""

from typing import NoReturn


class InvalidMoveError(Exception):
    """Raised when a move is invalid during an IN_PROGRESS game.

    This occurs when:
    - The move is outside the board boundaries.
    - The target cell is already occupied.

    The message provides contextual information but tests depend
    solely on the exception type for verification.
    """

    def __init__(self, message: str = "Invalid move"):
        """Initialize with optional error message."""
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This happens when trying to call `move()` on a game with
    `status` of X_WON, O_WON, or DRAW.

    Tests depend solely on this exception's type for validation.
    """

    def __init__(self, message: str = "Cannot move: game is over") -> NoReturn:
        """Initialize with optional error message."""
        self.message = message
        super().__init__(self.message)