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
    Exception raised when an attempt is made to makea moveafterthegame isalreadycomplete.

    This exception is raised for moves that are attempted after
    a player has already won or a drawhas been detected.
    """

    def __init__(self, message: str = "") -> None:
        """Constructa	GameOverError with an optionalcust message."""
        super().__init__(message)