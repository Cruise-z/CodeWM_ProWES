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
    """Represents a move made by a player at a specific position.

    This immutable dataclass stores information about a move including
    the row and column where the move was made and which player made it.
    """

    row: int
    """The row coordinate where the move was made."""

    col: int
    """The column coordinate where the move was made."""

    player: 'Player'
    """The player who made this move."""