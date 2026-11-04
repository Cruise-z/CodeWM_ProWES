"""
Error definitions for the Caro game implementation.

This module defines the custom exceptions used throughout the Caro game,
namely InvalidMoveError and GameOverError.
"""

class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This includes moves that are out-of-bounds or attempt to occupy
    a cell that is already taken.
    """

class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This occurs when trying to make a move in a game that has already
    been won or drawn.
    """