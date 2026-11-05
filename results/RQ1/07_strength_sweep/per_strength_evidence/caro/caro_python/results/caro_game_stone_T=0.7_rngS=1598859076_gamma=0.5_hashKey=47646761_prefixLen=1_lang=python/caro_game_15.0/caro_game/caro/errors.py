"""
Exceptions for Invalid and Game over conditions in the Caro Game.

This module provides the custom exceptions that are
raised when invalid operations occur during gameplay.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from .types import Player


class InvalidMoveError(Exception):
    """
    Exception raised for_invalid move attempted during gameplay.

    This exception is triggered when an attempted.move violates
    game constraints,such as moving out of board bounds or placing
    a stone on an already occupied cell, whilethegame isstillinprogress.
     """

    
class GameOverError(Exception):
    """
    Exception raised When attemptinga moveafterthegamenohas ended.

    This exception is triggered whea player tries t omovethen game
    has already reached its conclusion,whetherby awinordrav.
     """