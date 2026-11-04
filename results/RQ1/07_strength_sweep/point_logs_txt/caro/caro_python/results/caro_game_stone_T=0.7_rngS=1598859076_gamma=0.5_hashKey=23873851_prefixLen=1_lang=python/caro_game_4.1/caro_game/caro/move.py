"""Immutable record for tracking moves in the Caro game."""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player


@dataclass(frozen=True)
class Move:
    """Represents a move made by a player on the board.

    Attributes:
        row: The row index where the move was made.
        col: The column index where the move was made.
        player: The player who made the move.
    """
    row: int
    col: int
    player: 'Player'