"""
Error definitions for the Caro game implementation.

This module defines the custom exceptions used throughout the Caro game
implementation. These errors are designed to be informative yet simple
for testing purposes, relying primarily on exception type rather than
message content.
"""

from typing import Any


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This includes moves that are:
    - Out-of-bounds
    - Attempting to place a piece on an already occupied cell

    The exception message should be informative but tests rely only on
    the type of exception being raised.
    """

    def __init__(self, message: str = "Invalid move") -> None:
        """Initialize the InvalidMoveError with an optional message."""
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This occurs when trying to make a move in a game that has already
    been won or drawn. The game state is final at this point.
    """

    def __init__(self, message: str = "Game is over") -> None:
        """Initialize the GameOverError with an optional message."""
        self.message = message
        super().__init__(self.message)