"""
Board representation and operations for the Caro game.

This module provides the Board class, which manages the game state
as a grid of cells, each containing either a Player (X or O) or None.
"""

from typing import List, Optional, Tuple

from .types import Player


class Board:
    """Represents the game board for Caro.
    
    The board is a square grid of configurable size (default 15x15).
    Each cell can contain a Player (X or O) or None, representing an empty space.
    
    Attributes:
        size (int): The number of rows/columns in the board.
        grid (List[List[Optional[Player]]]): A 2D list representing the board.
    """

    def __init__(self, size: int = 15) -> None:
        """Initializes a new Board instance.
        
        Args:
            size (int): The size of the board (default 15).
            
        Raises:
            ValueError: If the size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size: int = size
        # Initialize an empty grid with None values
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Returns the occupant of a cell.
        
        This method assumes the coordinates are within bounds.
        Callers must ensure bounds are checked first.
        
        Args:
            row (int): The row index.
            col (int): The column index.
            
        Returns:
            Player | None: The player occupying the cell or None if empty.
        """
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Places a player's marker on a cell.
        
        This method assumes the coordinates are within bounds 
        and the cell is currently empty.
        The caller is responsible for validation.
        
        Args:
            row (int): The row index.
            col (int): The column index.
            player (Player): The player placing their marker.
        """
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Checks if a position (row, col) is within the board boundaries.
        
        Args:
            row (int): The row index.
            col (int): The column index.
            
        Returns:
            bool: True if the position is valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Checks if a cell is currently unoccupied.
        
        This method assumes the coordinates are within bounds.
        Callers must ensure bounds are checked first.
        
        Args:
            row (int): The row index.
            col (int): The column index.
            
        Returns:
            bool: True if the cell is None, False otherwise.
        """
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Checks if the board has no empty cells remaining.
        
        Returns:
            bool: True if the board is full, False otherwise.
        """
        # Iterate through each row and column to see if any cell is None
        # If none found, then the board is full
        return all(
            self.grid[i][j] is not None 
            for i in range(self.size) 
            for j in range(self.size)
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Returns a deep copy of the board grid.
        
        This allows external code to observe the board state 
        without affecting the original.
        
        Returns:
            List[List[Player | None]]: A fresh 2D list representing the board.
        """
        # Create a deep copy of the grid
        return [row.copy() for row in self.grid]