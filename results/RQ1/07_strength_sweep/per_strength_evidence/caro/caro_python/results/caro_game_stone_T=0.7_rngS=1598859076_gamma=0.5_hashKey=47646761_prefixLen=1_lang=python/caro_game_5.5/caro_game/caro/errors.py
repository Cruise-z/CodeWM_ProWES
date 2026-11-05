"""
Exceptions raised by the Caro game implementation.

This module defines the custom exceptions that are part of the public API
and are intended to be raised by the CaroGame engine under certain conditions.
"""

class InvalidMoveError(Exception):
    """
    Raised when a move is invalid while the game is in progress.

    This exception is raised when a player attempts to make a move that:
    - Is outside the bounds of the board
    - Target cell is already occupied

    This exception does not depend on any other modules in the package.
    """

class GameOverError(Exception):
    """
    Raised when attempting to make a move after the game has ended.

    This exception is raised when a player tries to make a move when the
    game status is not IN_PROGRESS (i.e. it's either X_WON, O_WON, or DRAW).

    This exception does not depend on any other modules in the package.
    """