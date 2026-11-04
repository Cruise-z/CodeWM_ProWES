"""Immutable record type for tracking game moves.

This module defines the Move class which records each action taken during a
Caro game. Each move captures the position where a player placed their stone
and which player made the move.

The data structure is designed to be immutable and lightweight, making it
suitable for history tracking and replaying game sequences.
"""

from dataclasses import dataclass
from typing import Final

from .types import Player

__all__ = ["Move"]


@dataclass(frozen=True)
class Move:
    """Immutable record of a single move in the Caro game."""

    row: Final[int]
    """Row coordinate of the played position."""
    
    col: Final[int]
    """Column coordinate of the played position."""
    
    player: Final[Player]
    """Player who made the move."""