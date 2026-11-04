"""
Exception definitions for the Caro game.
These exceptions are raised when game rules are violated.
"""

from typing import NoReturn


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is in progress."""

    def __init__(self, message: str = "Invalid move"):
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended."""

    def __init__(self, message: str = "Game is over"):
        self.message = message
        super().__init__(self.message)