"""Move record representation for Caro game tracking.

This module contains an immutable data class to record each move 
made during a game. Each Move captures the position where a marker
was placed and who placed it.

Classes:
    Move: Immutable record of a single move with row, column, and player information.
"""
from dataclasses import dataclass
from typing import Any

## caro/move.py

from caro.types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a single move.

    A Move is characterized by the row, column, and player who placed 
    their marker at the specified coordinates. This class is designed to
    support game replayability by storing historical data about moves.

    Properties:
        row (int): The horizontal index (0-based) on which the player
                   made the move.
        col (int): The vertical index (0-based) on which the player
                   made the move.
        player (Player): The enum representing the player who placed 
                        a marker at the specified coordinates.
    """

    row: int
    col: int
    player: Player