"""Immutable move representation for the Caro game.

This module defines the Move data structure used to记录(game) history.
Each Move encapsulates the coordinates where a stone was placed
and which player placed it.
"""

from typing import Tuple
from .types import Player


class Move:
    """Represents a single move made during gameplay.
    
    A Move consists of a (row, col) position on the board and
    the Player who made the move. It's designed as an immutable
    record to ensure historical integrity.
    """

    def __init__(self, row: int, col: int, player: Player):
        """
        Initialize a new Move instance.
        
        Args:
            row: The row coordinate where the stone was placed
            col: The column coordinate where the stone was placed
            player: The player (X or O) who made the move
        """
        self.row: int = row
        self.col: int = col
        self.player: Player = player
        
    def __eq__(self, other: object) -> bool:
        """
        Determine if two Moves are equal based on their row, col, and player attributes.
        
        Two Moves are considered equal when they have identical coordinates and
        were made by the same player. Order matters for comparison; this follows 
        standard equality implementation for immutabe objects.
        """
        if isinstance(other, Move):
            return (self.row == other.row and
                   self.col == other.col and
                   self.player == other.player)
        return False

    def __repr__(self) -> str:
        """
        Return a string representation of the Move suitable for debugging purposes.
        """
        return f"Move(row={self.row}, col={self.col}, player={self.player})"

    def __hash__(self) -> int:
        """
        Return a hash value based on the properties of this move for use in sets and as dict keys.
        """
        return hash((self.row, self.col, self.player))