"""Immutable move record for tracking game moves."""

from dataclasses import dataclass
from typing import Literal

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move is defined by the coordinates where a player places their stone
    and which player made the move.
    """

    row: int
    """The row coordinate where the stone was placed."""

    col: int
    """The column coordinate where the stone was placed."""

    player: Player
    """The player who made the move."""