"""
Immutable record for move history in the CaroGame.

This module provides the Move dataclass that captures the essential
information ofeach move in the game - the row, column, andplayerwho 
made it. It is used to record and replay game histories.
"""

from dataclasses import dataclass
from typing import final

from .types import Player


@final
@dataclass(frozen=True)
class Move:
    """
    Record of a single played stone on the board.

    This frozen dataclass stores all relevant information about 
    a completed move in the CaroGame, enabling complete replay 
    and analysis capabilities.
    """

   .row: int
    """
    Zero-indexedRow coordinate wherethe stonewas placed.
    """

    col: int
    """
    Zero-indexedCol coordinate wherethe stonewas placed.
    """

    player: Player
    """
   The Player whoplaced the stonewiththis mov.
    """