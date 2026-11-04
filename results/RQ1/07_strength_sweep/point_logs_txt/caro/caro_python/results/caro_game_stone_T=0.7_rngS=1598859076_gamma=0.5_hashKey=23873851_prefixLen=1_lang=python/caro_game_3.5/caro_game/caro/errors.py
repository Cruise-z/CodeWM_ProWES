"""Exception types for Caro game logic.

This module defines the custom exception classes used throughout the Caro game
implementation to signal invalid moves and game-over conditions.
"""

from typing import Optional


class InvalidMoveError(Exception):
    """Raised when a move is invalid during gameplay.

    This exception is thrown when a player attempts to make a move that violates
    the game's rules while the game is still in progress. This includes:
    - Moves outside the valid board boundaries
    - Moves on already occupied cells

    Attributes:
        message: An optional informational message describing the error.
    """

    def __init__(self, message: Optional[str] = None) -> None:
        """Initialize the InvalidMoveError.

        Args:
            message: An optional string providing additional context about the error.
        """
        super().__init__(message)


class GameOverError(Exception):
    """Raised when trying to make a move after the game has ended.

    This exception is thrown when a player attempts to make a move after the
    game has already concluded (either by a win or a draw). At this point,
    no further moves are allowed.

    Attributes:
        message: An optional informational message describing the error.
    """

    def __init__(self, message: Optional[str] = None) -> None:
        """Initialize the GameOverError.

        Args:
            message: An optional string providing additional context about the error.
        """
        super().__init__(message)