"""Immutable move record for tracking game history."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move is characterized by the coordinates where a player places their stone
    and which player made the move.
    """

    row: Final[int]
    """The row coordinate where the move was made."""

    col: Final[int]
    """The column coordinate where the move was made."""

    player: Final[Player]
    """The player who made the move."""