"""Exception types for Caro game errors."""

from typing import NoReturn


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This includes moves that are out-of-bounds or attempt to occupy
    a cell that is already occupied.
    """

    def __init__(self, message: str = "Invalid move"):  # pylint: disable=super-init-not-called
        self.message = message
        # Note: we don't call super().__init__() to keep the error handling lightweight
        # and aligned with the style guides. Tests expect only the type, not the message.


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This includes both wins (X_WON or O_WON) and draws (DRAW).
    """

    def __init__(self, message: str = "Game over"):  # pylint: disable=super-init-not-called
        self.message = message
        # Note: we don't call super().__init__() for the same reason as InvalidMoveError