"""Exception types for Caro game errors."""

from typing import NoReturn


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This includes moves that are out-of-bounds or attempt to occupy
    a cell that is already occupied.
    """

    def __init__(self, message: str = "Invalid move"):
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This includes attempting to move after a player has won or the game
    has ended in a draw.
    """

    def __init__(self, message: str = "Game is over"):
        self.message = message
        super().__init__(self.message)