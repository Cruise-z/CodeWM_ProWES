"""Immutable record for tracking moveHistory."""

from dataclasses import dataclass
from typing import Final
from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a move in CaroGame.

    Attributes:
        row: zeroindexed board position
        col: zeroindexed board position
        player: Player who placed the stone
    """
    row: int
    col: int
    player: Player