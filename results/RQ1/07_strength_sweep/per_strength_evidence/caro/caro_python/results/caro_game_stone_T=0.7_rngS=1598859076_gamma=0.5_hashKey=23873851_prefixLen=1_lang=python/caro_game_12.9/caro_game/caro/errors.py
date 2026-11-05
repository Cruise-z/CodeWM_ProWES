"""Custom exceptions for the Caro game."""

from typing import Optional


class InvalidMoveError(ValueError):
    """ raised when a move is invalid while the game is IN_PROGRESS
    (e.g., out-of-bounds or cell occupied).
    """

class GameOverError(ValueError):
    """raised when attempting to move after the game has ended (win or draw).
    """