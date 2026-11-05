"""Immutable move record for the Caro game."""
from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """An immutable record of a move in the Caro game."""
    row: int
    col: int
    player: Player