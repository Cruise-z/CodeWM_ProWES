"""Immutable record for move history in the Caro game."""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move is defined by the row and column coordinates where a player placed
    their stone, along with the player who made the move.

    This class is immutable, ensuring historical integrity of the game.
    """

    row: int
    """The zero-based row index of the move."""

    col: int
    """The zero-based column index of the move."""

    player: 'Player'
    """The player who made this move."""