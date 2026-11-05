"""
Immutable record representing a player's move in the CaroGame.

A Move captures the essential information about where and by whom
a stone was placed during the game.

Classes:
    Move: Immutable data class storing row, column, and Player.
"""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from.caro.types import Player


@dataclass(frozen=True)
class Move:
    """
    Represents a single move in the CaroGame.

    This frozen dataclass stores all the information about where a player
    placed their stone, enabling complete replayability and analysis.
    
    Attributes:
        row (int): Row index of the board where move occurred.
        col (int): Column index of the board where move occurred.
        player (Player): Which player made this move. Either Player.X or Player.O.
    """
    row: int
    col: int
    player: 'Player'