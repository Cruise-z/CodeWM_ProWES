"""Immutable move record for tracking game history.

This module defines the Move dataclass used to record each move made
during a Caro game. Each move contains the position where the stone was placed
and which player made the move.
"""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player

@dataclass(frozen=True)
class Move:
    """Immutable record of a single move in a Caro game.

    Attributes:
        row: The row coordinate where the move was made (0-based).
        col: The column coordinate where the move was made (0-based).
        player: The player who made this move (Player.X or Player.O).
    """
    row: int
    col: int
    player: 'Player'