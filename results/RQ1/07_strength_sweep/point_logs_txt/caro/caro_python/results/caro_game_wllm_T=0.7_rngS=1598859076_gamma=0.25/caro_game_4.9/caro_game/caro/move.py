"""
Data structure for representing a move in the Caro game.
This module defines the Move record which captures game history.
"""

from dataclasses import dataclass
from typing import Protocol

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a completed move in the game."""
    row: int
    col: int
    player: Player