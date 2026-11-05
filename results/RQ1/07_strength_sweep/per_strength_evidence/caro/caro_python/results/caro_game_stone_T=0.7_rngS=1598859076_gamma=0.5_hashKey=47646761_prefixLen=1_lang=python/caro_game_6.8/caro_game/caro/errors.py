"""
Exceptions raised by the CaroGame engine.

These exceptions are intended to provide clear signaling for
invalid game operations and game-ending states.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from .types import Player


class InvalidMoveError(Exception):
    """
    Raised when a move is invalid while the game is in progress.

    This includes moves that are:
    - Out-of-bounds
    - On an already occupied cell

    Examples:
        >>> raise InvalidMoveError("Position (0, 0) is occupied")
    """

    def __init__(self, message: str = "") -> None:
        """
        Initialize the InvalidMoveError.

        Args:
            message: An optional descriptive message.
        """
        super().__init__(message)


class GameOverError(Exception):
    """
    Raised when an attempt is made to make a move after the game has ended.

    This includes moves attempted after:
    - A player has won
    - The game has ended in a draw

    Examples:
        >>> raise GameOverError("Game already finished")
    """

    def __init__(self, message: str = "") -> None:
        """
        Initialize the GameOverError.

        Args:
            message: An optional descriptive message.
        """
        super().__init__(message)