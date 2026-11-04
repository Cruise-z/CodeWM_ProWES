"""
Board representation and operations for the Caro game.
This module handles the game board state and related validation.
"""

from typing import List, Optional, Self

from .types import Player


class Board:
    """Represents the game board as a 2D grid of Players or None."""
    
    def __init__(self, size: int = 15) -> None:
        """Initialize a square board of given size with empty cells.
        
        Args:
            size: The dimension of the square board (default 15).
            
        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size: int = size
        self.grid: List[List[Optional[Player]]] = [[None] * size for _ in range(size)]
    
    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at the specified position.
        
        Args:
            row: Row index.
            col: Column index.
            
        Returns:
            The Player occupying the cell, or None if empty.
            
        Raises:
            IndexError: If the coordinates are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Coordinates ({row}, {col}) are out of bounds")
        
        return self.grid[row][col]
    
    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player at the specified position.
        
        Args:
            row: Row index.
            col: Column index.
            player: Player to place at the position.
            
        Raises:
            IndexError: If the coordinates are out of bounds.
            ValueError: If the cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Coordinates ({row}, {col}) are out of bounds")
        
        if not self.is_empty(row, col):
            raise ValueError(f"Position ({row}, {col}) is already occupied")
        
        self.grid[row][col] = player
    
    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a position is within the board boundaries.
        
        Args:
            row: Row index.
            col: Column index.
            
        Returns:
            True if the coordinates are within [0, size), false otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size
    
    def is_empty(self, row: int, col: int) -> bool:
        """Check if a position is unoccupied.
        
        Args:
            row: Row index.
            col: Column index.
            
        Returns:
            True if the cell at the specified position is None, false otherwise.
            
        Raises:
            IndexError: If the coordinates are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Coordinates ({row}, {col}) are out of bounds")
        
        return self.grid[row][col] is None
    
    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.
        
        Returns:
            True if all cells have players; false if any empty cells exist.
        """
        return all(
            self.grid[i][j] is not None
            for i in range(self.size)
            for j in range(self.size)
        )
    
    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board state for external use.
        
        Returns:
            A new 2D list containing copies of all player references.
        """
        return [row.copy() for row in self.grid]