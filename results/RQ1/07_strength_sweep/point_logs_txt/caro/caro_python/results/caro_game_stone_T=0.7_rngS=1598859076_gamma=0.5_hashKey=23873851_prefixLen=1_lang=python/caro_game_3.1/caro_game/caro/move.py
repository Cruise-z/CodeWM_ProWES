"""Immutable record for tracking moves in a Caro game.

This module defines the Move dataclass which represents a single move
made by a player during a Caro game. Each move records the position
and player who made it.
"""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player

@dataclass(frozen=True)
class Move:
    """Immutable record of a player's move in a Caro game.

    Attributes:
        row: The row coordinate where the move was made.
        col: The column coordinate where the move was made.
        player: The player who made this move.
    """
    row: int
    col: int
    player: 'Player'