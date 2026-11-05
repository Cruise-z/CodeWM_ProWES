"""
Board representation and operations for the Caro game.
This module provides the Board class which manages the 15x15 grid,
occupancy tracking, bounds checking, and full detection.
"""

from typing import List, Optional, Tuple

from .types import Player


class Board:
    """Represents the game board for Caro.
    
    The board is a square grid of configurable size (default 15x15).
    Each cell can be occupied by a player (Player.X or Player.O) or
    be empty (None). 
    """

    def __init__(self, size: int = 15) -> None:
        """Initializes a new board with the given size.
        
        Args:
            size (int): The size of the square board. Defaults to 15.
            
        Raises:
            ValueError: If the size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
            
        self._size = size
        # Initialize with None for empty cells
        self._grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]
        
    @property
    def size(self) -> int:
        """Returns the size of the board."""
        return self._size
    
    def in_bounds(self, row: int, col: int) -> bool:
        """Checks if the given coordinates are within board boundaries.
        
        Args:
            row (int): The row coordinate.
            col (int): The column coordinate.
            
        Returns:
            bool: True if coordinates are within bounds, False otherwise.
        """
        return 0 <= row < self._size and 0 <= col < self._size
    
    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Returns the occupant of the cell at the given coordinates.
        
        Requires that coordinates are within bounds.
        
        Args:
            row (int): The row coordinate.
            col (int): The column coordinate.
            
        Returns:
            Player | None: The occupant player or None if empty.
            
        Raises:
            IndexError: If the coordinates are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell coordinates out of bounds")
            
        return self._grid[row][col]
    
    def is_empty(self, row: int, col: int) -> bool:
        """Checks if the cell at the given coordinates is empty.
        
        Requires that coordinates are within bounds.
        
        Args:
            row (int): The row coordinate.
            col (int): The column coordinate.
            
        Returns:
            bool: True if the cell is empty, False otherwise.
            
        Raises:
            IndexError: If the coordinates are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell coordinates out of bounds")
            
        return self._grid[row][col] is None
    
    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Places a player's marker on the cell at the given coordinates.
        
        Requires that coordinates are within bounds and the cell is currently empty.
        
        Args:
            row (int): The row coordinate.
            col (int): The column coordinate.
            player (Player): The player placing their marker.
            
        Raises:
            IndexError: If the coordinates are out of bounds.
            ValueError: If the cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell coordinates out of bounds")
            
        if not self.is_empty(row, col):
            raise ValueError(f"Cell ({row}, {col}) is not empty")
            
        self._grid[row][col] = player
        
    def is_full(self) -> bool:
        """Checks if the board has no empty cells remaining.
        
        Returns:
            bool: True if the board is full, False otherwise.
        """
        for row in range(self._size):
            for col in range(self._size):
                if self._grid[row][col] is None:
                    return False
        return True
    
    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Returns a deep copy of the board grid.
        
        This provides a snapshot for external viewing without
        exposing internal mutable state.
        
        Returns:
            list[list[Player | None]]: A fresh copy of the board grid.
        """
        # Creates a deep copy of the grid
        return [row.copy() for row in self._grid]