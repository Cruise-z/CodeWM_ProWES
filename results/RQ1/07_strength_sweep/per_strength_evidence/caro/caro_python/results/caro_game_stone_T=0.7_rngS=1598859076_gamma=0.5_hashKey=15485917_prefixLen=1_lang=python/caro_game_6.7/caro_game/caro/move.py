"""Immutable move record for tracking game moves."""

from dataclasses import dataclass
from typing import Literal

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move is characterized by the coordinates where a stone was placed
    and which player placed it.

    This class is intentionally immutable (frozen dataclass) to ensure
    move history remains stable and predictable.
    """

    row: int
    col: int
    player: Player