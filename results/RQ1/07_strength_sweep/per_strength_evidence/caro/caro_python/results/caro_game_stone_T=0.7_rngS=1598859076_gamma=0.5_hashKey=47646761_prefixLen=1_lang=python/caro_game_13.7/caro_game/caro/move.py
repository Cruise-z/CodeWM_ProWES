"""
Immutable record for move history in the Caro Game.

This module provides the Move data class which encapsulates
information about a single played stone on the board.
"""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from . types import Player


@dataclass(frozen=True)
class Move:
    """
    Represents a single played stone on the board.

    This frozen dataclass stores all relevant information about
    a completed move, including the player and position where a stone
    was placed. It serves as a persistent log entry in the CaroGame history.

    Immutability ensures that historical entries don't change after being recorded.
    """

    row: int
    """
    Zero-indexedRow coordinate wherethe stonewas placed.
     Must bewithin board bounds.
     """

    col: int
    """
    Zero-indexedColu nn coordinate wherethe stonewas placed.
     Must bewithin board bounds.
     """

    player: ' Player'
    """
   The Playerwhoplace d the ston e.
     Valid valuesare XorO.
     """