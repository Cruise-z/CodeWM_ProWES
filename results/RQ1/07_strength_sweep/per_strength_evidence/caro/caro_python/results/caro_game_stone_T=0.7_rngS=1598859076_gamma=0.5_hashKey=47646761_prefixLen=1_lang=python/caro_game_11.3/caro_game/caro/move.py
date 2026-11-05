"""
Immutable record for move history in the CaroGame.

This module provides the Move dataclass that captures the essential
information of each played stone: its position (row, col) and
which player placed it.
"""

from dataclasses import dataclass
from typing import final

from .types import Player


@final
@dataclass(frozen=True)
class Move:
    """
    Record of a single stone placement in the CaroGame.

    This immutable structure captures the row, column, and
    player associated with each valid move in the game.
    """

    row: int
    col: int
    player: Player