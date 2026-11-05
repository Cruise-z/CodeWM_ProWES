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

    This exception is raised when the game is in_progress and a move is attempted
    that violates game rules:
      - the cell coordinates are outside the board bounds
      - the target cell is already occupied

    Attributes:
        message: An informative description of the invalid move attempt.
    """

    def __init__(self, message: str = "Invalid move"):
        """
        Initialize the InvalidMoveError with an optional custom message.

        Args:
            message: The reason why the move is invalid
        """
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """
    Exception raised when an attempt is made to make a move when the game has already ended.

    This exception is raised when the game status is no longer IN_PROGRESS
    and a player tries to make another move.

    Attributes:
        message: An informative description of the attempt to play past the end
    """

    def __init__(self, message: str = "Game over, cannot make more moves"):
        """
        Initialize the GameOverError with an optional custom message.

        Args:
            message: The reason why the game has ended and moves are forbidden
        """
        self.message = message
        super().__init__(self.message)