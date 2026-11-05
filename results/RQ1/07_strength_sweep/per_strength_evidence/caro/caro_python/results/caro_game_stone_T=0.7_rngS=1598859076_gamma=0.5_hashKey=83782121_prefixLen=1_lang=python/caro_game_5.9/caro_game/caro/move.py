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
    placed their stone and the identity of that player. This information
    is used for maintaining game history and debugging.

    Attributes:
        row (int): The row coordinate of the move (0-based index).
        col (int): The column coordinate of the move (0-based index).
        player (Player): The player who made this move (Player.X or Player.O).
    """

    row: int
    col: int
    player: Player