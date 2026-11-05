"""
Board representation and operations for the Caro game.
This module handles the game board state and related utilities.
"""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board as a square grid."""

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
        self.size = size
        self.grid: List[List[Optional[Player]]] = [[None] * size for _ in range(size)]

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """
        Get the player at the specified cell (row, col).
        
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
        """
        Set the player at the specified cell (row, col).
        
        Args:
            row: Row index.
            col: Column index.
            player: Player to place at the cell.
            
        Raises:
            IndexError: If the coordinates are out of bounds.
            ValueError: If the cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Coordinates ({row}, {col}) are out of bounds")
        if not self.is_empty(row, col):
            raise ValueError(f"Cell ({row}, {col}) is already occupied")
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if the given coordinates are within the board bounds.
        
        Args:
            row: Row index.
            col: Column index.
            
        Returns:
            True if coordinates are valid (0 <= row < size and 0 <= col < size), false otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """
        Check if the specified cell is empty.
        
        Args:
            row: Row index.
            col: Column index.
            
        Returns:
            True if the cell at (row, col) is None, false otherwise.
            
        Raises:
            IndexError: If the coordinates are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Coordinates ({row}, {col}) are out of bounds")
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """
        Check if all cells on the board are filled.
        
        Returns:
            True if all cells contain a Player, false otherwise.
        """
        return all(
            self.grid[row][col] is not None
            for row in range(self.size)
            for col in range(self.size)
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """
        Create a deep copy of the board grid.
        
        Returns:
            A new 2D list containing the current board state.
        """
        return [row.copy() for row in self.grid]