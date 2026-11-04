"""
Exception definitions for the Caro game.
These exceptions are raised when game rules are violated.
"""

from typing import NoReturn


class InvalidMoveError(Exception):
    """
    Raised when a move is invalid while the game is in progress.
    This occurs when:
    - The move is outside the board boundaries
    - The cell at the move position is already occupied
    """

    def __init__(self, message: str = "Invalid move"):
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """
    Raised when attempting to make a move after the game has ended.
    This occurs when:
    - The game has already been won by a player
    - The game has ended in a draw
    """

    def __init__(self, message: str = "Game is over"):
        self.message = message
        super().__init__(self.message)