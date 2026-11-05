"""Immutable record representing a completed move in a Caro game.

A Move captures the essential information of a completed move:
- the row and column where the move was played
- the player who made the move

This data structure is designed to be immutable and serves as
a record in the game's move history.
"""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a completed move in Caro.

    A Move represents a single placement of a stone on the board,
    capturing where it was placed and by which player.
    """

    row: int
    """The row coordinate of the move on the board."""

    col: int
    """The column coordinate of the move on the board."""

    player: Player
    """The player who executed this move."""