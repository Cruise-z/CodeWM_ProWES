"""
Data structure for storing move history in the Caro game.

This module defines the Move data class, which captures the essential
information about each move made during gameplay. Each move is stored
as an immutable record containing the position (row, col) and the player
who made the move.
"""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A Move is an immutable record containing the coordinates where a player
    placed their piece and which player made the move. This information is
    stored in the game's history list.
    """

    row: int
    """The row coordinate where the piece was placed."""

    col: int
    """The column coordinate where the piece was placed."""

    player: Player
    """The player who made this move (either Player.X or Player.O)."""