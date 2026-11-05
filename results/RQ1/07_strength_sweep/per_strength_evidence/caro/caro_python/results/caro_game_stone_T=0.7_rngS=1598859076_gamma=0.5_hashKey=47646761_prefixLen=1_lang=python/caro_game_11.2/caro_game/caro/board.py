"""
Representation and management of the Caro Game board.

This module provides the Board class which encapsulates a square grid
of players and offers helper methods for checking cell validity,
occupation status, and determining if the board is full.
"""

from typing import final
from .types import Player


@final
class Board:
    """
    A square grid representation for the Caro Game.

    This class maintains a 2D list (matrix) representing a game board
    and offers utility methods for board manipulation and query.
    """

    def __init__(self, size: int = 15) -> None:
        """
        Initialize a square board of the specified size.

        Args:
            size: The dimension of the board (defaults to 15 for a standard game).
        
        Raises:
            ValueError: if size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be a positive integer.")
    
        self.size = size
        # Initialize grid with None for each position
        self.grid = [[None for _ in range(size)] for _ in range(size)]
    
    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if row and col positions lie within the board's boundaries.

        Args:
            row: The zero-based row index to check.
            col: The zero-based column index to check.
 
         Returns:
             True if both row and col satisfy 0 <= row < size and  0 <= col < size.
        """
        return 0 <= row < self.size and  0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Player | None:
        """
        Retrieve the player at the specified position.

        Args:
             row: The zero-based row index.
             col: The zero-based column index.
 
         Returns:
             The Player occupying that cell or None if unclaimed.
 
         Note:
             Caller ensures position is in bounds.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """
         Check if specified position is free (None).
 
         Args:
            	row: The zero-based row index.
             col: The zero-based column index.
 
         Returns:
             True if getCell(position) is None.
 
         Note:
             Caller ensures position is in bounds.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """
         Set the player at the specified position.
 
        Args:
            	row: The zero-based row index.
             col: The zero-based column index.
             player: The player to place at this position.
 
         Note:
             Caller ensures position is in bounds and unclaimed.
        """
        self.grid[row][col] = player
        
    def is_full(self) -> bool:
        """
         Check if board has no cells left to play on.
 
         Returns:
             True if none cells contain None.
        """
        for row in range(self.size):
           for col in range(self.size):
               if self.grid[row][col] is None:
                  return False
        return True

    def to_matrix(self) -> list[list[Player | None]]:
        """
         Create and return a shallow deep-copy of the internal grid.
 
         Returns:
             A new 2d list mirroring current grid content.
        """
        # Create new list to avoid external modification affecting internal grid
        return [row[:] for row in self.grid]