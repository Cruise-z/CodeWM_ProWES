"""
Representation and management of the Caro Game board.

This module provides the Board class which encapsulates the
underlying grid structure, cell management, and related validation
logic for positions within the board.
"""

from typing import final, List, Optional
from .types import Player


@final
class Board:
    """
    A square grid representation for the Caro Game.

    This class maintains a 2D list (matrix) representing a square board
    and offers utility methods for checking cell validity, placement,
    and game-ending states such as full board detection.
    """

    def __init__(self, size: int = 15) -> None:
        """
        Initialize a square board of given size.

        Args:
            size: The dimension (n) of the n-by-n game board.
                  Defaults to 15, consistent with the canonical implementation.

        Raises:
            ValueError: if size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be a positive integer.")
        
        self.size: int = size
        # Initialize with None to mark unplayed positions
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if row and column coordinates are valid for board dimensions.

        Args:
            row: The zero-based row index to check.
            col: The zero-based column index to check.

        Returns:
            True if both row and col satisfy 0 <= row < size and 0 <= col < size.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """
        Return the player occupying a given cell, if any.

        Requires the cell coordinates (row, col) be valid (in-bounds),
        typically checked by the caller prior or during move validation.

        Args:
            row: The zero-based row index of the cell.
            col: The zero-based column index of the cell.

        Returns:
             None if unplayed, Otherwise, a Player instance (Player.X or Player.Y).

         Note:
             Caller ensures in_bounds(row, col) before invoking this
              for safety, although this check is not enforced.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """
         Check if specified coordinates are empty (contain None).
         
          Requires the cell coordinates (row, col) be valid (in-bounds),
           usually ensured by the caller or move validation logic.
 
         Returns:
             True if getCell returns None for those coordinates.
 
         Note:
             Caller ensures in_bounds(row, col) before invoking this
              for safety, although this check is not enforced.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """
         Place the specified player at the designated position.
 
         Requires the cell coordinates (row, col) be valid and unplayed,
          often enforced before this via in_bounds and isEmpty checks.
 
         Does not perform validation; assumes correctness externally.
 
         Note:
             Caller ensures in_bounds(row, col) and is_empty(row, col) before
              invoking this for safety, although checks are not enforced.
        """
        self.grid[row][col] = player
        
    def is_full(self) -> bool:
        """
         Determine if board has no cells left to play on.
 
         Returns:
             True iff every element in the grid is Player (not None).
         """  
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                     return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
       """   
        Obtain an independent deep-copy of the internal grid state.
 
         Returns:
              New list-of-list representing current game board status.
              Mutating returned matrix does not affect the board itself.
        """
        # Create new list-of-list with deep-copied elements (None and Player instances are immutable)
        return [ row.copy() for row in self.grid ]