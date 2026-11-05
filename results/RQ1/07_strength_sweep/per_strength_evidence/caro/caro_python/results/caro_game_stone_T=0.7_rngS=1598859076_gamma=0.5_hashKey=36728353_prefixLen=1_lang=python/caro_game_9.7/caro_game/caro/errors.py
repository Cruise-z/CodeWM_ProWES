"""Domain-specific exceptions for Caro game logic.

These exceptions signal semantic errors during gameplay and
help maintain game invariants.
"""

from typing import Any


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is in progress.

    This occurs when:
        - The move is outside the board boundaries.
        - The target cell is already occupied.

    Message must be informative but tests depend solely on type.
    """

    def __init__(self, message: str = "Invalid move") -> None:
        super().__init__(message)
        self.message = message


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This occurs when trying to make a move after a win or draw has
    already been determined.

    Tests depend solely on type.
    """

    def __init__(self, message: str = "Cannot move: game is over") -> None:
        super().__init__(message)
        self.message = message