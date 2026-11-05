"""Immutable record type for tracking game moves.

This module defines the Move class which is used to record each move made
during a Caro game. Each move captures the row, column, and player who made
the move.

The Move class is designed to be immutable and is meant to be used as part
of a game history log.
"""

# The module follows the domain decomposition where move history entries
# must not import from engines or entrypoints. This ensures clean dependency
# structure and prevents cyclic imports.

__all__ = ["Move"]

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a single move in the Caro game.

    Each Move instance captures exactly the information necessary to
    record where and by whom a move was played.

    Attributes:
        row (int): The row coordinate of the move.
        col (int): The column coordinate of the move.
        player (Player): The player who made the move.
    """

    row: Final[int]
    col: Final[int]
    player: Final[Player]