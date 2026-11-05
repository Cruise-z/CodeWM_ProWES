"""
Board representation and operations for the Caro game.
This module provides the Board class responsible for storing game state,
managing cell positions, and validating board operations.
"""

from typing import List, Any
from .types import Player

class Board:
    """Represents the game board for Caro.
    
    The board is a square grid of specified size (default 15x15).
    Each cell can contain a Player (X or O) or be empty (None).
    """

    def __init__(self, size: int = 15) -> None:
        """Initializes a new Board with the given size.
        
        Args:
            size: The size of the board (default 15 for standard Caro).
                  Must be positive.
        """
        if size < 1:
            raise ValueError("Board size must be positive")
        self.size: int = size
        # Initialize an empty grid with None values
        self.grid: List[List[Player | None]] = [
            [None] * self.size for _ in range(self.size)
        ]

    def get_cell(self, row: int, col: int) -> Player | None:
        """Returns the occupant of the cell at (row, col) or None if empty.
        
        This method assumes the coordinates are within bounds.
        Pre-condition: in_bounds(row, col) must return True.
        
        Args:
            row: The row coordinate.
            col: The column coordinate.
            
        Returns:
            The Player (X or O) if the cell is occupied, otherwise None.
        """
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the cell at (row, col) to be occupied by the given player.
        
        This method assumes the coordinates are within bounds and the cell is empty.
        Pre-condition: in_bounds(row, col) must return True and is_empty(row, col) must return True.
        
        Args:
            row: The row coordinate.
            col: The column coordinate.
            player: The player to set the cell to (either Player.X or Player.O).
        """
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Checks if the given coordinates are within the board boundaries.
        
        Args:
            row: The row coordinate.
            col: The column coordinate.
            
        Returns:
            True if the coordinates are within bounds (0 <= row < size and 0 <= col < size),
            False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Checks if the cell at (row, col) is currently empty (contains None).
        
        This method assumes the coordinates are within bounds.
        Pre-condition: in_bounds(row, col) must return True.
        
        Args:
            row: The row coordinate.
            col: The column coordinate.
            
        Returns:
            True if the cell is None, False otherwise.
        """
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Checks if the board has no empty cells remaining.
        
        This is used for detecting draw conditions.
        
        Returns:
            True if every cell on the board contains either Player.X or Player.O,
            False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Player | None]]:
        """Returns a deep copy of the board grid.
        
        This allows external code to observe board contents without modifying the actual state.
        
        Returns:
            A new 2D list representing the board grid.
        """
        # Perform a deep copy of rows and columns
        return [row.copy() for row in self.grid]