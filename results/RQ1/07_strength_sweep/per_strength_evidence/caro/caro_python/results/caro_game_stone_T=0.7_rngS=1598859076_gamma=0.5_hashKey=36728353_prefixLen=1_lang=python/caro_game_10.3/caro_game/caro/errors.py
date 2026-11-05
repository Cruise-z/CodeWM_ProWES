"""Domain-specific exceptions for Caro game logic.

These exceptions signal semantic errors during gameplay and
help maintain game invariants.
"""

from typing import Any


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is in progress.

    This occurs when:
        - attempting to place on an occupied cell
        - attempting to place outside the board limits
    """

    def __str__(self) -> str:
        return "Invalid move attempt: out of bounds or cell already occupied."


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This occurs when:
        - attempting to make a move when the status is not IN_PROGRESS
    """

    def __str__(self) -> str:
        return "Cannot perform move: game is already over."