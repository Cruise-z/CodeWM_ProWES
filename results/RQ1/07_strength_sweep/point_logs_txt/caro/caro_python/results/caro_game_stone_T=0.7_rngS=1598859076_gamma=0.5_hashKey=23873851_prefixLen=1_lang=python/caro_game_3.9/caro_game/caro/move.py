"""Immutable record for tracking moves in the Caro game."""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player

@dataclass(frozen=True)
class Move:
    """Represents a move in the Caro game.

    A move is defined by the row and column where a player places their stone,
    along with the player who made the move.
    """
    row: int
    col: int
    player: 'Player'