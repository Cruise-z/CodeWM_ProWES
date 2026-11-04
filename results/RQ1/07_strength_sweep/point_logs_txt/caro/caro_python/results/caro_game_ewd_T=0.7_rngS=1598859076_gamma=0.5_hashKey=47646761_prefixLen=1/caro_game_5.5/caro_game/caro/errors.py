"""
Exceptions raised by the Caro game implementation.

This module defines the custom exceptions that are part of the public API
and are intended to be raised by the CaroGame engine under certain conditions.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from .types import Player


class InvalidMoveError(Exception):
    """
    Exception raised when an attempted move is invalid.

    This exception is raised when the game is in progress and a move is attempted
    that violates game rules such as moving out of bounds or into an already occupied cell.
    """

    def __init__(self, message: str = "Invalid move attempted.") -> None:
        """
        Initialize the InvalidMoveError with an optional custom message.

        Args:
            message: An informative string describing the nature of the invalid move.
        """
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """
    Exception raised when an attempt is made to make a move after the game has ended.

    This exception is raised when the game status is no longer IN_PROGRESS,
    indicating that no more moves are allowed (either a player has won or it's a draw).
    """

    def __init__(self, message: str = "Cannot make a move in a completed game.") -> None:
        """
        Initialize the GameOverError with an optional custom message.

        Args:
            message: An informative string describing why the move is not allowed.
        """
        self.message = message
        super().__init__(self.message)