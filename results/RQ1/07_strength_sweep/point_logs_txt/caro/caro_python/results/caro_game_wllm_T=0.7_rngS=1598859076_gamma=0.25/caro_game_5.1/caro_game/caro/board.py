"""
Board representation and operations for the Caro game.
This module handles the game board state and related validation.
"""

from typing import List, Self

from .types import Player


class Board:
    """Represents the game board as a square grid of Players or None."""
    
    def __init__(self, size: int = 15) -> None:
        """
        Initialize the board with a given size.
        
        Args:
            size: The dimension of the square board (default 15).
            
        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size: int = size
        self.grid: List[List[Player | None]] = [[None] * size for _ in range(size)]
    
    def get_cell(self, row: int, col: int) -> Player | None:
        """
        Get the player at the specified position.
        
        Args:
            row: The row index.
            col: The column index.
            
        Returns:
            The player at the specified position or None if empty.
            
        Raises:
            IndexError: If the position is out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell position out of bounds")
        
        return self.grid[row][col]
    
    def set_cell(self, row: int, col: int, player: Player) -> None:
        """
        Set the player at the specified position.
        
        Args:
            row: The row index.
            col: The column index.
            player: The player to place at the specified position.
            
        Raises:
            IndexError: If the position is out of bounds.
            ValueError: If the cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell position out of bounds")
        
        if not self.is_empty(row, col):
            raise ValueError("Cannot set cell that is not empty")
        
        self.grid[row][col] = player
    
    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if a position is within the board bounds.
        
        Args:
            row: The row index.
            col: The column index.
            
        Returns:
            True if the position is within the board bounds, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size
    
    def is_empty(self, row: int, col: int) -> bool:
        """
        Check if a cell at the specified position is empty.
        
        Args:
            row: The row index.
            col: The column index.
            
        Returns:
            True if the cell is empty (contains None), False otherwise.
            
        Raises:
            IndexError: If the position is out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell position out of bounds")
        
        return self.grid[row][col] is None
    
    def is_full(self) -> bool:
        """
        Check if all cells on the board are occupied.
        
        Returns:
            True if all cells are occupied, False otherwise.
        """
        return all(
            self.grid[i][j] is not None
            for i in range(self.size)
            for j in range(self.size)
        )
    
    def to_matrix(self) -> List[List[Player | None]]:
        """
        Create a deep copy of the board as a matrix.
        
        Returns:
            A new 2D list containing the current board state.
        """
        return [row.copy() for row in self.grid]