"""Immutable record type for tracking game moves.

This module defines the Move class which records each action taken during
a Caro game. Each move captures the position where a player placed their
stone and which player made the move.

The data structure is designed to be immutable and lightweight, making it
suitable for history tracking and replaying game sequences.
"""

# The module follows the domain decomposition where move history entries
# must not import from engines or other orchestration components.

__all__ = ["Move"]

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a single move in the Caro game.

    A move is characterized by the row and column where a player placed
    their stone and which player made the move. This class is designed to
    be a simple data container with no behavior, supporting history
    tracking and replay mechanisms.

    Attributes:
        row (int): The zero-based vertical index (0 to size-1) on the board.
        col (int): The zero-based horizontal index (0 to size-1) on the board.
        player (Player): The player who executed this move.
    """

    row: int
    col: int
    player: Player

    def __post_init__(self) -> None:
        """Validate the integrity of the move after instantiation.

        This ensures the row and column values are non-negative integers.
        """
        if not isinstance(self.row, int) or self.row < 0:
            raise ValueError("Move row must be a non-negative integer.")
        
        if not isinstance(self.col, int) or self.col < 0:
            raise ValueError("Move column must be a non-negative integer.")
        
        if not isinstance(self.player, Player):
            raise ValueError("Move player must be a Player enumeration value.")
            
    def __repr__(self) -> str:
        """Provide a developer-friendly representation of the move."""
        return f"Move(row={self.row}, col={self.col}, player={self.player})"
        
    def __eq__(self, other: Any) -> bool:
        """Compare Moves for equality based on all attributes."""
        if not isinstance(other, Move):
            return False
        
        return (
            self.row == other.row and
            self.col == other.col and
            self.player == other.player
        )
    
    def __hash__(self) -> int:
        """Enable use of moves in sets and as dictionary keys."""
        return hash((self.row, self.col, self.player))