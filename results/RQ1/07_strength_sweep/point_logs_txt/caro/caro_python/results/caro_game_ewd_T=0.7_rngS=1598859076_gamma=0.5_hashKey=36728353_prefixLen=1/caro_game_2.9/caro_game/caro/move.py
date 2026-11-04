"""Immutable record for tracking game moves."""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move is characterized by the row and column where a player placed their stone,
    along with the player who made the move.
    """

    row: int
    col: int
    player: Player