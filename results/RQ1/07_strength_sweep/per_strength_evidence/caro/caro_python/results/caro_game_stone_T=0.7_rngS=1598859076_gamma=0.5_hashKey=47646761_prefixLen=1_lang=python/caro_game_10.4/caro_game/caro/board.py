"""
Board representation and operations for the CaroGame.

This module provides the Board class which encapsulates a square grid
of players or None, implementing basic operations for checking cell
occupancy, boundaries, and game status.
"""

from typing import List, Tuple, TYPE_CHECKING

if TYPE_CHECKING:
    from .types import Player


class Board:
    """
    Represents the playing board for a CaroGame.
    
    A square grid of fixed size (defaults to 15x15) where each position
    is either None (empty) or a Player (occupied).
    """

    def __init__(self, size: int = 15) -> None:
        """
        Initialize a square board of given size.
        
        Args:
            size: The dimension of the board (defaults to 15)
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")
        
        self.size: int = size
        self.grid: List[List["Player | None"]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if row and col positions are valid for board dimensions.
        
        Args:
            row: Row index to check
            col: Column index to check

        Returns:
            True if both row and col indexes are valid, False otherwise
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> "Player | None":
        """
        Return the player at the specified position or None if unoccupied.
        
        Requires: in_bounds(row, col) is True
        Args:
            row: Row index
            col: Column index 

        Returns:
            Player occupying cell or None if unoccupied
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """
        Check if specified position is free (None).
        
        Requires: in_bounds(row, col) is True
        
        Args:
            row: Row index
            col: Column index 

        Returns:
           True if position is free, False if already occupied
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: "Player") -> None:
        """
        Assign player to specified position.
        
        Requires: in_bounds(row, col) is True and is_empty(row, col) is True
         
        Args:
             row: Row index
             col:Column  index
             player: Player to assign  
        """
        self.grid[row][col] = player
        
    def is_full(self) -> bool:
        """
        Check if board has no.empty slots remaining.
       
        Returns:
             True if board is completely full, False if any slots are empty
       """   
        for row in range(self.size):
           for col in range(self.size):
               if self.grid[row][col] is None:
                  return False
       return True

    def to_matrix(self) -> List[List["Player | None"]] :
       """"
         Create and return a shallow deep-copy of the internal grid representation.
       
        This method provides external code a way  observe  current game board without direct mutation.
       
        Retuns:
              New list-of-list representing current grid state
       """  
       
       # Create new matrix with identical content but independently mutable
       return [ row[:] for row in  self.grid]