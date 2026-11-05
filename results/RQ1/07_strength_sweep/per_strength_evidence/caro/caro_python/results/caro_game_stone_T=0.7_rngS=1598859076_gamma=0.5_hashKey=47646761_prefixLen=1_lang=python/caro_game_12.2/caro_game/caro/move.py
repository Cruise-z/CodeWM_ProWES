"""
Immutable record for move history tracking.

This module provides the Move data class which encapsulates
information about a single played stone on the board.
"""

from dataclasses import dataclass
from typing import final

from .types import Player


@final
@dataclass(frozen=True)
class Move:
    """
    Record of a single played stone.

    Represents a completed move in the CaroGame, storing the
    position where a stone was placed and which player placed it.
    """

   .row: int
    """
    Zero-indexed Row coordinate where the stone was placed.
    """

    col: int
    """
    Zero-indexed Column coordinate where the stone was placed.
    """

    player: Player
    """
    player Whoplaced the stonerepresentedbythis moverecord.
    """