"""Immutable move record for tracking game history."""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player

@dataclass(frozen=True)
class Move:
    """Record of a single move in the Caro game.

    This immutable class captures the essential information about a move:
    the player who made it, and the row and column where it was placed.
    """

    row: int
    """The row index where the move was made."""

    col: int
    """The column index where the move was made."""

    player: "Player"
    """The player who made this move."""