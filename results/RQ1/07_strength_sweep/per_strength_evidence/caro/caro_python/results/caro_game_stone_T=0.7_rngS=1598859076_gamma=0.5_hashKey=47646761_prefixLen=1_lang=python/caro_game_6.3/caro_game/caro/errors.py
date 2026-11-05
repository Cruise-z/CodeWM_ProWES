"""
Exceptions raised by the Caro game implementation.

This module defines the custom exceptions that are part of the public API
and are intended to be raised by the CaroGame engine under certain conditions.
"""

class InvalidMoveError(Exception):
    """
    Exception raised when an attempted move is invalid.

    This exception is raised when a player tries to make a move that:
    - Is out of the board bounds
    - Target cell is already occupied

    This exception is only raised while the game is in_progress.
    """

    def __init__(self, message: str = "Invalid move"):
        """
        Initialize the InvalidMoveError with an optional custom message.

        Args:
            message: An informative string describing the nature of the invalid move.
        """
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """
    Exception raised when an attempt is made to make a move after the game has ended.

    This exception is raised when a player tries to make a move when the game
    is no longer in_progress (either a player has won or the board is full, resulting in a draw).
    """

    def __init__(self, message: str = "Game is over"):
        """
        Initialize the GameOverError with an optional custom message.

        Args:
            message: An informative string indicating the game has ended.
        """
        self.message = message
        super().__init__(self.message)