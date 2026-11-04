"""
Board representation and operations for the Caro game.

This module provides the Board class, which manages the game state on a
square grid. The board stores the positions of stones and provides methods
for checking cell validity, occupancy, and board completeness.
"""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for a Caro game.
    
    The board is a square grid of specified size (default 15x15). Each cell can
    either be empty (None) or occupied by a player's stone (Player.X or Player.O).
    
    Attributes:
        size (int): The size of the square board (number of rows/columns).
        grid (List[List[Optional[Player]]]): The 2D representation of the board.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new Board with the given size.
        
        Args:
            size (int): The size of the square board. Must be >= 1.
            
        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size: int = size
        # Initialize with empty cells (None values)
        self.grid: List[List[Optional[Player]]] = [
            [None] * self.size for _ in range(self.size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.
        
        Args:
            row (int): The row coordinate to check.
            col (int): The column coordinate to check.
            
        Returns:
            bool: True if the coordinates are within bounds, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying the cell at the given coordinates.
        
        Requires that the coordinates are within bounds.
        
        Args:
            row (int): The row coordinate of the cell.
            col (int): The column coordinate of the cell.
            
        Returns:
            Optional[Player]: The player occupying the cell, or None if empty.
            
        Raises:
            IndexError: If the coordinates are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell coordinates are out of bounds")
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the cell at the given coordinates is empty.
        
        Requires that the coordinates are within bounds.
        
        Args:
            row (int): The row coordinate of the cell.
            col (int): The column coordinate of the cell.
            
        Returns:
            bool: True if the cell is empty, False otherwise.
            
        Raises:
            IndexError: If the coordinates are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell coordinates are out of bounds")
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the cell at the given coordinates to be occupied by a player.
        
        Requires that the coordinates are within bounds and the cell is currently empty.
        
        Args:
            row (int): The row coordinate of the cell.
            col (int): The column coordinate of the cell.
            player (Player): The player who occupies the cell.
            
        Raises:
            IndexError: If the coordinates are out of bounds.
            ValueError: If the cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell coordinates are out of bounds")
        if not self.is_empty(row, col):
            raise ValueError("Cannot set a cell that is already occupied")
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with stones.
        
        Returns:
            bool: True if all cells contain stones, False otherwise.
        """
        return all(
            self.grid[row][col] is not None 
            for row in range(self.size) 
            for col in range(self.size)
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the board grid for external viewing.
        
        Returns:
            List[List[Optional[Player]]]: A new 2D list representing the board.
        """
        return [row.copy() for row in self.grid]