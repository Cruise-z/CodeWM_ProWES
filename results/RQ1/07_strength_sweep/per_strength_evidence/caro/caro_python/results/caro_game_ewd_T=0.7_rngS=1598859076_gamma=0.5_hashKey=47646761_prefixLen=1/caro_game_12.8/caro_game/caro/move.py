"""
Immutable record for move history tracking in the CaroGame.

This module provides the Move dataclass that captures the essential
information of each played stone: its position and whose stone it was.
"""

from dataclasses import dataclass
from typing import TYPE_CHECKING

from.caro.types import Player


@dataclass(frozen=True)
class Move:
    """
    Record of a single played stone in the CaroGame.

    Represents a completed move by storing the player,
    and row/column indices.
    """
    row: int
    col: int
    player: Player