"""Immutable record for tracking moves in the Caro game."""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player

@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move is defined by the row and column coordinates where a player
    placed their stone, along with the player who made the move.
    
    This is an immutable record intended for history tracking.
    """
    row: int
    col: int
    player: 'Player'