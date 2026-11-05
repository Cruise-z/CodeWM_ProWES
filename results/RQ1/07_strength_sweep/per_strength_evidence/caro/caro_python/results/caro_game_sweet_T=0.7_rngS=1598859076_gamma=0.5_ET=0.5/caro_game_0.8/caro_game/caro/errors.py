"""Exception types for Caro game validation and state management."""

from typing import NoReturn


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This includes moves that are out-of-bounds or attempt to occupy a cell
    that is already occupied.
    """

    def __init__(self, message: str = "Invalid move") -> None:
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to move after the game has ended.

    This occurs when trying to make a move in a game that is already won or drawn.
    """

    def __init__(self, message: str = "Game is over") -> None:
        self.message = message
        super().__init__(self.message)