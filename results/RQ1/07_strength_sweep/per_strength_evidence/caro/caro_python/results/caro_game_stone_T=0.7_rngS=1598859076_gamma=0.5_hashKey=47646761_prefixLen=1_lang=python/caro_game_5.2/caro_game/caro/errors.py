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
    - Attempts to place a stone on an already occupied cell

    The message should be informative but tests rely solely on the type of the exception.
    """

    def __init__(self, message: str = "Invalid move"):
        """
        Initialize the InvalidMoveError.

        Args:
            message: An optional descriptive message for the error.
        """
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """
    Raised when an attempt is made to make a move after the game has ended.

    This exception is raised when a player tries to make a move when the
    game status is no longer IN_PROGRESS (i.e. it's either X_WON, O_WON, or DRAW).

    Tests rely solely on the type of the exception.
    """

    def __init__(self, message: str = "Game is over"):
        """
        Initialize the GameOverError.

        Args:
            message: An optional descriptive message for the error.
        """
        self.message = message
        super().__init__(self.message)