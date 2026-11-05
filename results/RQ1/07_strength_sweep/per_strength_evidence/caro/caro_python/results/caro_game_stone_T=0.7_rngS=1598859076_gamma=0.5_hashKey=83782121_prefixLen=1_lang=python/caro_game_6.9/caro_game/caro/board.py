"""
Board representation and operations for the Caro game.
This module provides the Board class which manages the 15x15 grid,
occupancy tracking, bounds checking, and full detection.
"""

from typing import List, Optional, Tuple

from .types import Player


class Board:
    """Represents the game board for Caro.
    
    The board is a size x size grid where each cell can be occupied by a player
    or remain empty (None). Default size is 15.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the given size.
        
        Args:
            size: The size of the square board (default 15).
            
        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self._size: int = size
        # Initialize an empty grid
        self._grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within board boundaries.
        
        Args:
            row: Row coordinate to check.
            col: Column coordinate to check.
            
        Returns:
            True if coordinates are within bounds, False otherwise.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the occupant of a cell.
        
        This method assumes the caller ensures coordinates are in bounds.
        
        Args:
            row: Row coordinate of cell to retrieve.
            col: Column coordinate of cell to retrieve.
            
        Returns:
            The player who occupies the cell or None if empty.
        """
        return self._grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell is empty.
        
        This method assumes the caller ensures coordinates are in bounds.
        
        Args:
            row: Row coordinate of cell to check.
            col: Column coordinate of cell to check.
            
        Returns:
            True if the cell is None (empty), False otherwise.
        """
        return self._grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a cell to be occupied by a player.
        
        This method assumes the caller ensures coordinates are in bounds and
        the cell is currently empty.
        
        Args:
            row: Row coordinate of cell to set.
            col: Column coordinate of cell to set.
            player: The player who occupies the cell.
        """
        self._grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with stones.
        
        Returns:
            True if every cell contains a player, False otherwise.
        """
        for row in range(self._size):
            for col in range(self._size):
                if self._grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board grid.
        
        This provides a snapshot for external viewing without exposing
        the internal mutable structure.
        
        Returns:
            A new 2D list representing the board.
        """
        return [row.copy() for row in self._grid]