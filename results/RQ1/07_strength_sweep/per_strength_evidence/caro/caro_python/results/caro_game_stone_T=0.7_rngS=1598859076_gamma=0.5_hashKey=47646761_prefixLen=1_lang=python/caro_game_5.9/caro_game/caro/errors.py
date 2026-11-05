"""
Exceptions raised by the Caro game implementation.

This module defines the custom exceptions that are part of the public API
and are intended to be raised by the CaroGame engine under certain conditions.
"""

class InvalidMoveError(Exception):
    """
    Raised when an attempted move is invalid.

    This exception is raised when the game is in progress and a move
    fails one of the validity checks:
      - Position is out of board bounds
      - Position is already occupied
    """

    pass


class GameOverError(Exception):
    """
    Raised when an attempt is made to make a move after the game has ended.

    This exception is raised when the game status is no longer IN_PROGRESS,
    indicating that a player has already won or the board is full (draw).
    """

    pass