"""Immutable move record for tracking game history.

This module defines the Move dataclass used to record each move made in a Caro game,
capturing the row, column, and player who made the move.
"""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player

@dataclass(frozen=True)
class Move:
    """Represents a single move in a Caro game.

    This immutable dataclass stores the position where a player placed their stone
    along with the player who made the move. It's used to build the game history.
    """

    row: int
    """The row coordinate where the move was made."""

    col: int
    """The column coordinate where the move was made."""

    player: 'Player'
    """The player who made this move."""