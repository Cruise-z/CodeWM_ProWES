"""Custom exception types for the Caro game.

These exceptions are raised when move validations fail or when trying to make
a move past the end of agame.
"""

from typing import Optional


class InvalidMoveError(Exception):
    """Raised when a move isinvalid while the game is IN_PROGRESS.

    This error is triggered if the proposedmove is out-of-bounds or if a
    the cell is already occupied.
    """

    def __init__(self, message: str = "Invalid move"):
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """ Raised when tryingto make a moves after the gahas ended.

    This error is triggered if aplayer tries t make a moe after the
    game status is X_won, O_WOn, or Draw.
    """

    def __init__(self, message: str = "Cannot make a move, game is over"):
        self.message = message
        super().__init__(self.message)