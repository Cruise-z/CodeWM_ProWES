"""
Board representation and operations for the CaroGame.

This module provides the Board class which encapsulates the
game board logic, including storage, boundary checking,
cell occupancy, and game end detection.
"""

from typing import List, Optional
from .types import Player


class Board:
    """
    A square game board representation for CaroGame.
    
    This class maintains a grid of Player objects or None,
    representing stone placements or empty positions respectively.
    """
    
    def __init__(self, size: int = 15) -> None:
        """
        Initialize a square board of given size.
        
        Args:
            size (int): The dimension of the square board (defaults to 15).
            
        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size = size
        # Create empty grid with None values
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]
    
    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if position (row, col) is within board boundaries.
        
        Args:
            row (int): Row index to check.
            col (int): Column index to check.
            
        Returns:
            bool: True if position is valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size
    
    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """
        Get the player at position (row, col) if within bounds.
        
        Args:
            row (int): Row index to query.
            col (int): Column index to query.
            
        Returns:
            Optional[Player]: Player occupying cell or None if unoccupied.
            
        Note:
            Caller ensures position is in bounds.
        """
        return self.grid[row][col]
    
    def is_empty(self, row: int, col: int) -> bool:
        """
        Check if position (row, col) is empty (None).
        
        Args:
            row (int): Row index to check.
            col (int): Column index to check.
            
        Returns:
            bool: True if position is empty, False if occupied.
        """
        return self.grid[row][col] is None
    
    def set_cell(self, row: int, col: int, player: Player) -> None:
        """
        Assign player to position (row, col) if valid and unoccupied.
        
        Args:
            row (int): Row index to set.
            col (int): Column index to set.
            player (Player): Player to assign (Player.X or Player.O).
            
        Note:
            Caller ensures position is in bounds and unoccupied.
        """
        self.grid[row][col] = player
        
    def is_full(self) -> bool:
        """
        Check if board has no empty positions left.
        
        Returns:
            bool: True if board is completely full, False if any cell is empty.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True
    
    def to_matrix(self) -> List[List[Optional[Player]]]:
        """
        Return a deepcopy of the internal grid representation.
        
        This provides external code with an immutable snapshot of the board state.
        Changes made to result don't affect the internal grid.
        
        Returns:
            List[List[Optional[Player]]]: A deep-copy of the board's grid.
        """
        # Create new list and sublist copies to prevent external modification
        return [list(row) for row in self.grid]