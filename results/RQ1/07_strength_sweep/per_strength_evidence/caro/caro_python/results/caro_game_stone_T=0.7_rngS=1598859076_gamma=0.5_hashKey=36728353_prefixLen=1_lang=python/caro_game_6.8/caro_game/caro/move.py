"""Immutable record for capturing move history in Caro game.

This module defines the Move data structure that is used to track
player actions during gameplay. Each Move instance records the
coordinates where a player placed their piece along with the player
who made the move.
"""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a single move in the Caro game.

    A Move captures all information necessary to reconstruct a
    historical action: the player who made the move, and where
    they played it on the board.
    """

    row: int
    """Row coordinate of the move on the board (0-based index)."""

    col: int
    """Column coordinate of the move on the board (0-based index)."""

    player: Player
    """The player who executed this move (Player.X or Player.O)."""