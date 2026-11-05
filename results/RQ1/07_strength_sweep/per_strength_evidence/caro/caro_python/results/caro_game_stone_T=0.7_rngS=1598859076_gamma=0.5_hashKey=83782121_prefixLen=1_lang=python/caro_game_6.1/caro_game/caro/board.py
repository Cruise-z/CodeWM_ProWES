"""
Board representation and operations for the Caro game.
This module provides the Board class which manages the 15x15 grid and its operations.
"""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro.
    
    The board is a square grid of specified size (default 15x15) where players
    take turns placing their stones. Each cell can either be empty (None) or 
    occupied by a player's stone (Player.X or Player.O).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the given size.
        
        Args:
            size: The number of rows/columns in the square board. Must be >= 1.
            
        Raises:
            ValueError: If the size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size: int = size
        # Initialize with None values representing empty cells
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.
        
        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.
            
        Returns:
            True if the coordinates are within bounds, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the occupant of a cell.
        
        Pre-condition: The caller ensures (row, col) are in_bounds.
        
        Args:
            row: The row of the cell.
            col: The column of the cell.
            
        Returns:
            The player who occupies the cell, or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell is empty.
        
        Pre-condition: The caller ensures (row, col) are in_bounds.
        
        Args:
            row: The row of the cell.
            col: The column of the cell.
            
        Returns:
            True if the cell is empty, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a cell to be occupied by a player.
        
        Pre-condition: The caller ensures (row, col) are in_bounds and is_empty.
        
        Args:
            row: The row of the cell.
            col: The column of the cell.
            player: The player who occupies the cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with stones.
        
        Returns:
            True if every cell is occupied, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the board grid for external viewing.
        
        This method creates a copy of the internal grid to prevent external
        modification from affecting the board state.
        
        Returns:
            A matrix (list of lists) containing the board state.
        """
        # Create a deep copy of the grid
        return [row.copy() for row in self.grid]