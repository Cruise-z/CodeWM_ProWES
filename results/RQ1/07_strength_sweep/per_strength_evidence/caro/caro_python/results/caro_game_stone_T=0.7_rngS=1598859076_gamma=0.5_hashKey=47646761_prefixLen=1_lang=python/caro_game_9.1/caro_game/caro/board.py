"""
Board representation and operations for the CaroGame.

This module provides the Board class which encapsulates a square grid
of players (or None for empty cells) and offers helper methods for
bounds checking, cell manipulation, and game status determination.
"""

from typing import List, Protocol
from .types import Player


class _BoardProtocol(Protocol):
    """
    Protocol defining minimal interface for board-like objects.
    
    This is used for type hinting in rules.py which only needs to read
    from the board, not write or modify its state.
    """
    def get_cell(self, row: int, col: int) -> Player | None: ...
    
    def in_bounds(self, row: int, col: int) -> bool: ...


class Board:
    """
    Represents the playing board for a CaroGame.
    
    A square grid of fixed size (15x15 default) where each cell can contain
    a Player (either 'X' or 'O') or be empty (None).
    """
    def __init__(self, size: int = 15) -> None:
        """
        Initialize a square board.
        
        Args:
            size: The dimension of the board (defaults to 15 for a standard game).
            
        Raises:
            ValueError: if size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size = size
        # Create empty grid with None for each position
        self.grid: List[List[Player | None]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def get_cell(self, row: int, col: int) -> Player | None:
        """
        Gets the player at the specified position.
        
        Args:
            row: The zero-based row index.
            col: The zero-based column index.
            
        Returns:
            Player if position contains a stone, None for empty.
        """
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """
        Assigns a player to an empty grid location.
        
        Args:
            row: The zero-based row index.
            col: The zero-based column index.
            player: The player to place at the cell.
        """
        self.grid[row][col] = player
        
    def in_bounds(self, row: int, col: int) -> bool:
        """
        Checks whether the specified coordinates are valid for this board.
        
        Args:
            row: The zero-based row index.
            col: The zero-based column index.
            
        Returns:
             True if both row and col are valid (0 <= row < size and 0 <= col < size).
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """
        Checks that a cell is occupied with None (representing an empty slot).
        
        Args:
            	row: The zero-based row index.
            	col: The zero-based column index.
            		
         Returns:
            	True if getCell returns None, indicating an empty slot.
        """
        return self.grid[row][col] is None
            
    def is_full(self) -> bool:
        """
         Determines whether all grid positions hold a stone (are occupied) 
         and none are empty.
       
        Return:
              True if this board has no cells set to None.
        """
        for row in range(self.size):
           for col in range(self.size):
               if self.grid[row][col] is None:
                  return False
        return True

    def to_matrix(self) -> List[List[Player | None]]:
        """
         Returns a shallow deep-copy of the internal grid state.
       
        Return:
              New list-of-list representing current occupation of the board.
        """
        # Create new matrix with identical structure and content
        return [list(row) for row in self.grid]