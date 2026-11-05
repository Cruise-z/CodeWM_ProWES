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
        """Construct an InvalidMoveError with an optional custom message."""
        super().__init__(message)


@final
class GameOverError(Exception):
    """
    Exception raised when an attempt is made to make a move 
    after the game has already ended.

    This exception is raised for moves that are attempted
    while status is not IN_PROGRESS (either Won or Draw).
    """

    def __init__(self, message: str = "") -> None:
        """Construct a GameOverError with an optional custom message."""
        super().__init__(message)