"""
Exceptions raised by the CaroGame engine.

This module contains all custom exceptions that may be raised
during gameplay to communicate various invalid states or
termination conditions.
"""

from typing import final


@final
class InvalidMoveError(Exception):
    """
    Exception raised when an attempted move isinvalid.

    This exception is raised for moves that are outside the
    boundaries of the board or on an already occupied cell,
    but ONLY while the game is in_progress.
    """

    def __init__(self, message: str = "") -> None:
        """Construct an InvalidMoveError with an optionally provided error message."""
        super().__init__(message)


@final
class GameOverError(Exception):
    """
    Exception raised when an attempt is made to make a move 
    on a game that is no longer in_progress.

    This exception is raised after one player has already won
    or if the board is completely full resulting in a draw.
    """

    def __init__(self, message: str = "") -> None:
        """Construct a GameOverError with an optionally provided error message."""
        super().__init__(message)