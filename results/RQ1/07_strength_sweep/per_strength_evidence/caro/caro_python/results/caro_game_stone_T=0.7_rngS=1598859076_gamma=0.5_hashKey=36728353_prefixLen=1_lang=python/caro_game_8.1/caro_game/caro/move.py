"""Immutable record for capturing move history in Caro game."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a single move in Caro game.

    Stores the position where a player made their move along with which player
    made it. This is used to track game history and can be useful for
    replaying or analyzing game sequences.

    Attributes:
        row: The horizontal index (0-based) of the played position.
        col: The vertical index (0-based) of the played position.
        player: The player who made the move.
    """

    row: Final[int]
    col: Final[int]
    player: Final[Player]