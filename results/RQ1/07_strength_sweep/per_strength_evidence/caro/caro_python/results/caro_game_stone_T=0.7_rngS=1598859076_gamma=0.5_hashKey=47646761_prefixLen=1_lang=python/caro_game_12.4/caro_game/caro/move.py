"""
Immutable record for move history in the CaroGame.

This module provides the Move dataclass that captures the essential
information of each played stone: its position (row, col) and
which Player (X or O) made the move.
"""

from dataclasses import dataclass
from typing import final

from .types import Player


@final
@dataclass(frozen=True)
class Move:
    """
    Record of a single movement in the CaroGame.

    Each move is defined by the row and column coordinates where the
    stone was placed, together with the Player who played it.
    This class is intended to form the history of the CaroGame.
    """

    row: int
    col: int
    player: Player