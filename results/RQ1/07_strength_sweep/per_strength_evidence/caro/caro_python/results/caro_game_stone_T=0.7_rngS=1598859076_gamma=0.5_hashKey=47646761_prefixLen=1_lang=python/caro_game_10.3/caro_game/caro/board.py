"""
Board representation and operations for the CaroGame.

This module provides the Board class which encapsulates a square grid
of players or None, implementing basic operations for checking cell
occupancy, boundaries, and game status.
"""

from typing import List, Tuple
from .types import Player


class Board:
    """
    Represents the playing board for a CaroGame.
    
    A square grid of fixed Size initialized with None cells representing
   empty positions. The board enforces bounds and can detect if positions
   are occupied or if the board is completely full.
    """
    
    def __init__(self, size: int = 15) -> None:
        """
        Initialize a square board of given Size.
        
        Args:
            size: The dimension of the square board (defaults to 15).
            
        Raises:
            ValueError: if size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")
        
        self.size = size
        # Initialize grid with None for each position
        self.grid: List[List[Player | None]] = [[None for _ in range(size)] for _ in range(size)]
    
    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if row and col correspond to an valid position within the board.
        
        Args:
            row: The zero-based row index.
            col: The zero-based column index.
                
        Returns:
             True if both row and col satisfy  0 <= row < size and  0 <= col < size.
        """
        return 0 <= row < self.size and 0 <= col < self.size
    
    def get_cell(self, row: int, col: int) -> Player | None:
        """
        Return the player occupying a given cell, if any.
        
        Args:
             row: The zero-based row index.
             col: The zero-based column index.
             
        Preconditions:
             Must be valid (in_bounds) indices.
             
        Returns:
             None if unoccupied, Otherwise, The Player who owns that cell.
        """
        return self.grid[row][col]
    
    def set_cell(self, row: int, col: int, player: Player) -> None:
        """
         Set a cell occupied by the specified player.
         
          Args:
              row: The zero-based row index.
              col: The zero-based column index.
              player: The player to place at the cell.
                
         Preconditions:
             Must be valid (in_bounds) indices.
             Cell is free (is_empty returns True) at the time set.
        """
        self.grid[row][col] = player
        
    def is_empty(self, row: int, col: int) -> bool:
        """
         Check if specified position is free (None).
         
          Args:
              row: The zero-based row index.
              col: The zero-based column index.
                
         Preconditions:
             Must be valid (in_bounds) indices.
             
        Return:
             True if position is free (None).
         """  
        return self.grid[row][col] is None
            
    def is_full(self) -> bool:
        """
         Check if board has no spaces available (all cells filled with Players)
         
          Args:
              None
          
         Returns:
              True if board is completely full.
        """
        for row in range(self.size):
           for col in range(self.size):
               if self.is_empty(row, col):
                   return False
        return True
    
    def to_matrix(self) -> List[List[Player | None]]:
        """
         Create and return a deeply copied representation
         
          Args:
              None
          
         Returns:
              New list-of-list representing current grid state.
        """
        return [row[:] for row in self.grid]