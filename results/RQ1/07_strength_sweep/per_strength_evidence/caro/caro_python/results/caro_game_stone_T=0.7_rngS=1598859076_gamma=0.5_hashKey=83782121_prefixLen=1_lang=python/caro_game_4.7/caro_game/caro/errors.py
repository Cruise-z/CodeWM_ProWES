"""
Error definitions for the Caro game implementation.

This module defines the custom exceptions used throughout the Caro game
implementation. These errors are designed to be informative yet simple
for testing purposes, relying primarily on exception type rather than
message content.
"""

from typing import Any


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This includes moves that are out-of-bounds or attempt to occupy
    a cell that is already taken. The game state remains unchanged
    when this error is raised.
    """

    def __init__(self, *args: Any) -> None:
        """Initialize the InvalidMoveError with optional message."""
        super().__init__(*args)


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This occurs when trying to make a move in a game that has already
    been won or drawn. The game state remains unchanged when this error
    is raised.
    """

    def __init__(self, *args: Any) -> None:
        """Initialize the GameOverError with optional message."""
        super().__init__(*args)