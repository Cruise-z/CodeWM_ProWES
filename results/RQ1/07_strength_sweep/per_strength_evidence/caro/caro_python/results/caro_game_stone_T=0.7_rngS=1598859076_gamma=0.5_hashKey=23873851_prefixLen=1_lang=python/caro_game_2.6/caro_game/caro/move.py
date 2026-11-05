"""Immutable move record for tracking game actions.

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

    A move consists of a row coordinate, column coordinate, and the player who made it.
    This class is immutable, meaning its attributes cannot be modified after creation.
    """

    row: int
    """The row index where the move was made."""

    col: int
    """The column index where the move was made."""

    player: 'Player'
    """The player who made this move."""