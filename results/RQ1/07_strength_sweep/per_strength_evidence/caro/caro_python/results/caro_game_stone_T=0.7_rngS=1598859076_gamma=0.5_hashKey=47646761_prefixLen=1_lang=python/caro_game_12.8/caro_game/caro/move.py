"""
Immutable record for game move history.

This module provides the Move data class which encapsulates
information about a single played stone on the board.
Each Move instance is intended to be immutable and contains
row, column, and Player who played the Move.
"""

from dataclasses import dataclass
from ._types import Player


@dataclass(frozen=True)
class Move:
    """
    Record of a single played stone on the board.

    This frozen dataclass stores all relevant information about
    a played stone: its position (row, col) and whose stone it was.
    Instances should be immutable and can safely be stored in
    game histories without side-effects.
    """
    row: int
    col: int
    player: Player