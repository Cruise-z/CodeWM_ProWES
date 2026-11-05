"""Immutable move record for tracking game history."""

from dataclasses import dataclass
from typing import NoReturn

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move is characterized by the row and column where the player
    placed their stone, and which player made the move.
    """

    row: int
    col: int
    player: Player