"""Immutable move record for tracking game actions.

This module defines the Move dataclass used to record each move made
during a Caro game. Each move captures the position where a player
placed their stone and which player made the move.
"""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player

@dataclass(frozen=True)
class Move:
    """Represents a single move in a Caro game.

    A move records the location (row, col) where a player placed their
    stone and which player made the move. This is an immutable record
    intended for tracking game history.
    """

    row: int
    """The row index where the move was made."""

    col: int
    """The column index where the move was made."""

    player: "Player"
    """The player who made this move."""