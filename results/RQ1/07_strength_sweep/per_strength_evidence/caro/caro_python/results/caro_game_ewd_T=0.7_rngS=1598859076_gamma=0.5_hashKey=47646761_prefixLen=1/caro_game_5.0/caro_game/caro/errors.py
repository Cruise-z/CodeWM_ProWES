"""
Exceptions raised by the Caro game implementation.

This module defines the custom exceptions that are part of the public API
and are used to signal invalid moves or attempts to play after game completion.

These exceptions are intended to be imported and used by external code
that interacts with the CaroGame engine, including test cases.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    # This is only for type checking purposes
    from .types import Player


class InvalidMoveError(Exception):
    """
    Exception raised when an attempted move is invalid.

    This exception is raised when the game state indicates that a move is invalid,
    such as when the cell coordinates are out of bounds or the cell is already occupied.

    This exception does NOT contain any additional information in its message,
    as the focus of the testing is on the type of the exception being raised.
    """

    pass


class GameOverError(Exception):
    """
    Exception raised when an attempt is made to make a move after the game has ended.

    This exception is raised when the current game status is either X_WON, O_WON,
    or DRAW and a player tries to make another move.

    This exception does NOT contain any additional information in its message,
    as the focus of the testing is on the type of the exception being raised.
    """

    pass