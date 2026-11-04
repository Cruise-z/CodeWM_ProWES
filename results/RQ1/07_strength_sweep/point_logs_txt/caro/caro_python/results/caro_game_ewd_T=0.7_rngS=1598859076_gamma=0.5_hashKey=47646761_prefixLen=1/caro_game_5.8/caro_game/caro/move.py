"""
Immutable record representing a move in the Caro game.

This module provides the Move dataclass that captures the essential information
about a player's move: the row and column coordinates, and the player who made
the move. Moves are immutable records stored in the CaroGame's history.
"""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from .types import Player


@dataclass(frozen=True)
class Move:
    """
    Represents a single move in the Caro game.

    A move is defined by the row and column coordinates where a player placed
    their stone, and the player who made that move. This record is immutable,
    ensuring historical integrity in the game's move history.

    Attributes:
        row: The zero-based row index of the cell where the move occurred.
        col: The zero-based column index of the cell where the move occurred.
        player: The Player (X or O) who made this move.
    """

    row: int
    col: int
    player: 'Player'