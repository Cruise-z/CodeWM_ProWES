"""Immutable move record for tracking game moves."""

from dataclasses import dataclass
from typing import Literal

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move is defined by the coordinates where a player places their stone
    and which player made the move.

    This is an immutable record class, meaning its attributes cannot be modified
    after initialization, ensuring that history entries remain stable.

    Attributes:
        row: The row index where the stone was placed (0-based).
        col: The column index where the stone was placed (0-based).
        player: The player who made the move (Player.X or Player.O).
    """

    row: int
    col: int
    player: Player