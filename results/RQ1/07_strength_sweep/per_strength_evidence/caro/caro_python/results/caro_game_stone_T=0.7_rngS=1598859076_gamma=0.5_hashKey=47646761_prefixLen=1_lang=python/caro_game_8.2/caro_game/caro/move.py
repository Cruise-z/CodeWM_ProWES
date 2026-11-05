"""
Immutable record for move history in the CaroGame.

Each Move object represents a single played stone on the board,
including its position and the player who played it.
"""

from dataclasses import dataclass
from.caro.types import Player


@dataclass(frozen=True)
class Move:
    """
    Represents a single played stone on the board.

    A Move is an immutable record consisting of:
      - row: The zero-based row index of the board position
      - col: The zero-based column index of the board position
      - player: The Player who played the stone
    """

    row: int
    col: int
    player: Player