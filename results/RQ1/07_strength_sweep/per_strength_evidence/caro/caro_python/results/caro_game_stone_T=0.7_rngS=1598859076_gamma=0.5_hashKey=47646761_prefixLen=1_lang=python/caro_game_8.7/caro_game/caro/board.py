"""
Board representation and operations for the CaroGame.

This module provides the Board class which encapsulates the
game board logic, including storage, bounds checking,
cell occupancy, and game end detection.
"""

from typing import List, Optional
from .types import Player


class Board:
    """
    A square game board representation for CaroGame.
    
    The board is implemented as a 2D list of Player or None,
    representing stone placements or empty positions respectively.
    """
    def __init__(self, size: int = 15) -> None:
        """
        Initialize a square board of the specified size.
        
        Args:
            size (int): The dimension of the square board. Must be >= 1.
                        Defaults to 15 for standard gameplay.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")
        
        self.size: int = size
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]
    
    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if the specified position is within the board's boundaries.
        
        Args:
            row (int): Row index to check.
            col (int): Column index to check.
            
        Returns:
            bool: True if both row and col are valid indices, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size
    
    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """
        Get the player occupying a specific position, if any.
        
        Requires the cell coordinates to be valid (in_bounds).
        
        Args:
            row (int): Row index of the cell.
            col (int): Column index of the cell.
            
        Returns:
            Optional[Player]: The player at the specified position, or None if empty.
        """
        return self.grid[row][col]
    
    def is_empty(self, row: int, col: int) -> bool:
        """
        Check if a specific position is occupied by no player.
        
        Requires the cell coordinates to be valid (in_bounds).
        
        Args:
            row (int): Row index of the cell.
            col (int): Column index of the cell.
            
        Returns:
            bool: True if position is free (None), False if already occupied.
        """
        return self.grid[row][col] is None
    
    def set_cell(self, row: int, col: int, player: Player) -> None:
        """
        Assign a player to occupy a specific position.
        
        Requires the cell coordinates to be valid (in_bounds) and
        for that position to currently be empty (is_empty) before setting.
        This method is intended to be exclusively used through the
        game orchestration layer.
        """
        self.grid[row][col] = player
        
    def is_full(self) -> bool:
        """
        Check if all positions of the board have stones placed.
        This indicates a draw condition.
        
        Returns:
            bool: True if board is completely full, False if at least one position is free.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True
    
    def to_matrix(self) -> List[List[Optional[Player]]]:
        """
        Return a shallow deep-copy of the internal grid representation.
        This enables read-only external access to current game board status.
        Changes made to this returned matrix do not affect the internal grid.
        This method is used primarily by the Game class for its public board() access
        and for testing.
        """
        return [row[:] for row in self.grid]