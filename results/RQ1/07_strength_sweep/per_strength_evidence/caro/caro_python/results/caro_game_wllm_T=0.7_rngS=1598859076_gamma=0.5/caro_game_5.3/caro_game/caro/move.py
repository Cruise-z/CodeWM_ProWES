"""
Immutable Move record for tracking game history in the Caro game.
"""

from dataclasses import dataclass
from typing import Protocol

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a move made by a player at a specific position."""

    row: int
    col: int
    player: Player