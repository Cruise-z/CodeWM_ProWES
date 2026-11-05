"""
Exceptions raised by the CaroGame engine.

This module contains all custom exceptions that may be raised
during gameplay to communicate various invalid states.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from.caro.types import Player


class InvalidMoveError(Exception):
    """
    Exception raised when an attempted moves isinvalid.

    This includes moves that are:
        - out of the board bounds
        - onto an already occupied cell
    """

    
class GameOverError(Exception):
    """
    Exception raised when an attempt is made to play 
    a move when the game has already ended.

    This happens when the status is either X_WON, O_WON, OR DRAW.
    """