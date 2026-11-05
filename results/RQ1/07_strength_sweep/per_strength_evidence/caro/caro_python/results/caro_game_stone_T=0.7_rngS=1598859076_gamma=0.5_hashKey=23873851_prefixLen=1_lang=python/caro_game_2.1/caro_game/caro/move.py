"""Immutable move record for tracking game history.

This module defines the Move dataclass which represents a single move
in the Caro game, storing the position and player who made the move.
"""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player

@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move is characterized by the row and column where a player placed
    their stone, along with the player who made the move.

    Attributes:
        row: The row index where the move was made (0-based).
        col: The column index where the move was made (0-based).
        player: The player (X or O) who made this move.
    """
    row: int
    col: int
    player: 'Player'