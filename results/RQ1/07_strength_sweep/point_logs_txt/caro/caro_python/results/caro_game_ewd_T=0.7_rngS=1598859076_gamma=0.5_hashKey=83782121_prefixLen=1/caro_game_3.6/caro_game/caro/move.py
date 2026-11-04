"""Immutable record representing a move in the Caro game."""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a move made by a player at a specific position."""

    row: int
    col: int
    player: Player