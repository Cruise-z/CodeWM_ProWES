"""
Immutable record representing a move in a Caro game.

This module provides the Move dataclass that captures the essential information
about a player's move: the row and column coordinates, and the player who made it.
Each Move instance is immutable, ensuring historical integrity.
"""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from .types import Player


@dataclass(frozen=True)
class Move:
    """
    Represents a single move in a Caro game.

    A Move is an immutable record that captures the row, column, and player associated
    with a particular action taken during gameplay. It is used to track the history of the game.
    """

    row: int
    """
    The zero-based row index where the move was made.
    """

    col: int
    """
    The zero-based column index where the move was made.
    """

    player: "Player"
    """
    The player who made this move. Either Player.X or Player.O.
    """