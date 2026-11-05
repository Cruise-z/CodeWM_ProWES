"""
Exceptions raised by the Caro game implementation.

This module defines the custom exceptions that are part of the public API
and are used to signal invalid moves and game-over conditions.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    # This is only for type checking purposes
    from .types import Player


class InvalidMoveError(Exception):
    """
    Exception raised when a move is invalid.

    This exception is raised when a player attempts to make a move that
    violates game rules, such as moving out of bounds or to an already
    occupied cell, while the game is still in progress.
    """

    def __init__(self, message: str = "Invalid move"):
        """
        Initialize the InvalidMoveError.

        Args:
            message: An informative message describing the nature of the invalid move.
        """
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """
    Exception raised when attempting to make a move after the game has ended.

    This exception is raised when a player tries to make a move when the game
    is no longer in progress, i.e. when the status is X_WON, O_WON, or DRAW.
    """

    def __init__(self, message: str = "Game is over"):
        """
        Initialize the GameOverError.

        Args:
            message: An informative message indicating that the game has ended.
        """
        self.message = message
        super().__init__(self.message)