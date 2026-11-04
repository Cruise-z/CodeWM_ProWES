"""
Exceptions raised by the Caro game implementation.

This module defines the custom exceptions that are part of the public API
and are used to signal invalid moves or attempts to play after game completion.

These exceptions are intended to be imported and used by external code
that interacts with the CaroGame engine, including test cases.
"""

from typing import Optional


class InvalidMoveError(Exception):
    """
    Exception raised when an attempted move is invalid.

    This exception is raised when a move violates game rules:
    - The move is outside the board bounds
    - The target cell is already occupied

    This exception is only raised for moves made during an IN_PROGRESS game.
    """

    def __init__(self, message: str = "Invalid move"):
        """Initialize with an optional custom message."""
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """
    Exception raised when attempting to make a move after game completion.

    This exception is raised when trying to call 'move()' on a CaroGame that
    has already ended (either in a win or draw state).

    This exception is always raised for moves that happen after game status
    is no longer IN_PROGRESS, regardless of board position or validity.
    """

    def __init__(self, message: str = "Game over, no more moves allowed"):
        """Initialize with an optional custom message."""
        self.message = message
        super().__init__(self.message)