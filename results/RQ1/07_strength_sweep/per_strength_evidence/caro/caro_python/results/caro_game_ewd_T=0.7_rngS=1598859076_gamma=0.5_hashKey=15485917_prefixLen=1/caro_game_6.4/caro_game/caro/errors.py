"""Custom exception types for the Caro game."""

from typing import Optional


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This error is triggered when:
    - The move is outside the board boundaries
    - The target cell is already occupied
    """

    def __init__(self, message: Optional[str] = None) -> None:
        super().__init__(message or "Invalid move")


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This error is triggered when trying to make a move when the game
    status is not Status.IN_PROGRESS (i.e., the game has ended with
    a win or a draw).
    """

    def __init__(self, message: Optional[str] = None) -> None:
        super().__init__(message or "Game is over")