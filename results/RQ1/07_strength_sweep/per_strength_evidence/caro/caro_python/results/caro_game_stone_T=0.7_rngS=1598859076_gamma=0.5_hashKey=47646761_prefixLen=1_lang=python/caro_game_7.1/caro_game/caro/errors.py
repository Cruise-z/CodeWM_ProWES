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
    Raised when an attempted move is invalid while the game is in progress.

    This includes moves that are:
    - Out-of-bounds
    - On an already occupied cell

    This exception does not alter game state.
    """

    def __init__(self, message: str = "Invalid move"):
        """
        Initialize the InvalidMoveError.

        Args:
            message: An informative description of the invalid move.
        """
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """
    Raised when an attempt is made to make a move after the game has ended.

    This includes moves attempted after:
    - A player has won
    - The game has resulted in a draw

    This exception does not alter game state.
    """

    def __init__(self, message: str = "Game is over"):
        """
        Initialize the GameOverError.

        Args:
            message: An informative description of the game being over.
        """
        self.message = message
        super().__init__(self.message)