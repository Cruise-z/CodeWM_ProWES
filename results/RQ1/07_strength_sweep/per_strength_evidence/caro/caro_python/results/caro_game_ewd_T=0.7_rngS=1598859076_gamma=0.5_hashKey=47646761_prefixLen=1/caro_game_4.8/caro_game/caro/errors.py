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

    This exception is raised when a player tries to make a move that violates
    the basic rules of the game such as moving out of bounds or into an
    already occupied cell, while the game is still active (IN_PROGRESS).

    Attributes:
        message: An informative string describing the nature of the invalid move.
    """

    def __init__(self, message: str = "Invalid move"):
        """
        Initialize the InvalidMoveError with an optional custom message.

        Args:
            message: A string describing the reason for the invalid move.
                     Defaults to 'Invalid move'.
        """
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """
    Exception raised when attempting to make a move in a completed game.

    This exception is raised when a player tries to make a move in a game that
    has already ended, either due to a win or a draw. It ensures that no moves
    can be made after the outcome of the game has been decided.

    Attributes:
        message: An informative string indicating that the game has already ended.
    """

    def __init__(self, message: str = "Game over, cannot make more moves"):
        """
        Initialize the GameOverError with an optional custom message.

        Args:
            message: A string indicating that no further moves are allowed.
                     Defaults to 'Game over, cannot make more moves'.
        """
        self.message = message
        super().__init__(self.message)