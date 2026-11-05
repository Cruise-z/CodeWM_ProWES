"""Immutable move record for tracking game history."""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player

@dataclass(frozen=True)
class Move:
    """Record of a player's move including position and player."""

    row: int
    col: int
    player: 'Player'