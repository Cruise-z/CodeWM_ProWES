"""
Exceptions raised by the CaroGame engine.

These exception classes are part of the publicAPI and are exported
by caro/__init__.py. They must be importable without side-effects
and cannot import from orchestration layers like caro.game or entrypoints like Main.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from .types import Player


class InvalidMoveError(Exception):
    """
    Raised when an attempted move isInvalidMoveError.
    
    This exception is triggered either:
      - When the game has already ended (GameOverError takes precedence),
      - Or when the specified coordinates are outside the board bounds,
      - Or when the target cell has already been occupied.

    Message must be informative but tests rely solely on the type of the exception.
    """

    def __init__(self, message: str = "Invalid move"):
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """
    Raised when an attempt is made to make a move in a game that is no longer in progress.
    
    This happens when the status is X_WON, O_WON, OR DRAW.
    This exception has priority over InvalidMoveError checks during move validation.

    Message must be informative but tests rely solely on the type of the exception.
    """

    def __init__(self, message: str = "Game over, cannot make more moves"):
        self.message = message
        super().__init__(self.message)