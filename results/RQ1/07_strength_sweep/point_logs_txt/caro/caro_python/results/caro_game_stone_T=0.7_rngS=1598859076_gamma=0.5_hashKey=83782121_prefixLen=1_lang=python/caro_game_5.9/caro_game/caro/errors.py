"""
Error definitions for the Caro game implementation.

This module provides the custom exceptions used throughout the Caro game
implementation. These errors are designed to be informative and help
diagnose issues in game state and move validation.
"""

from typing import Any


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This includes moves that:
    - Are out-of-bounds
    - Attempt to occupy a cell that is already taken

    The exception message should be informative but tests rely only on
    the type of exception raised.
    """

    def __init__(self, message: str = "Invalid move") -> None:
        """Initialize the InvalidMoveError with an optional custom message."""
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This occurs when a player tries to make a move after the game has
    reached a terminal state (either a win or a draw).
    
    Tests rely only on the type of exception raised.
    """

    def __init__(self, message: str = "Game is over") -> None:
        """Initialize the GameOverError with an optional custom message."""
        self.message = message
        super().__init__(self.message)