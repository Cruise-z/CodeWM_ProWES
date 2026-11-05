"""Immutable move record for tracking game history."""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player

@dataclass(frozen=True)
class Move:
    """Record of a single move in the Caro game.

    This immutable data class captures the essential information about
    a played move: the coordinates (row, col) and the player who made it.
    """

    row: int
    col: int
    player: 'Player'