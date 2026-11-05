"""Exception definitions for the Caro game."""

from typing import NoReturn


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This includes moves that are out-of-bounds or attempt to occupy a non-empty cell.
    """

    def __init__(self, message: str = "Invalid move"):  # noqa: D107
        super().__init__(message)


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This occurs when trying to move while the game status is X_WON, O_WON, or DRAW.
    """

    def __init__(self, message: str = "Game is over"):  # noqa: D107
        super().__init__(message)