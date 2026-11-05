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
        """Check if the given coordinates are within board boundaries.
        
        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.
            
        Returns:
            True if coordinates are within valid range [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying the cell at the given coordinates.
        
        Requires: Coordinates are within bounds (checked by callers).
        
        Args:
            row: The row coordinate.
            col: The column coordinate.
            
        Returns:
            The Player (X or O) if the cell is occupied, None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the cell at the given coordinates is empty.
        
        Requires: Coordinates are within bounds (checked by callers).
        
        Args:
            row: The row coordinate.
            col: The column coordinate.
            
        Returns:
            True if the cell is None, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the cell at the given coordinates to be occupied by a player.
        
        Requires: Coordinates are within bounds and cell is currently empty.
        
        Args:
            row: The row coordinate.
            col: The column coordinate.
            player: The player placing their stone.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board has no empty cells remaining.
        
        Returns:
            True if every cell contains a player's stone, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board grid.
        
        This provides a snapshot of the board state for external viewing
        without allowing modifications through the returned matrix.
        
        Returns:
            A new 2D list containing copies of all player references and None.
        """
        return [row.copy() for row in self.grid]