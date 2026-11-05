"""Immutable record for tracking moves in the Caro game."""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player


@dataclass(frozen=True)
class Move:
    """Represents a move in the Caro game.

    A move records the position where a player placed their stone,
    along with which player made the move.
    """

    row: int
    """The row index where the move was played."""

    col: int
    """The column index where the move was played."""

    player: "Player"
    """The player who made this move."""