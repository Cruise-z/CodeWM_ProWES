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

    This immutable dataclass stores information about a move made during gameplay,
    including the position where the move was played and which player made it.
    It is used to build the game's history.
    """

    row: int
    """The row coordinate where the move was played."""

    col: int
    """The column coordinate where the move was played."""

    player: "Player"
    """The player who made this move."""