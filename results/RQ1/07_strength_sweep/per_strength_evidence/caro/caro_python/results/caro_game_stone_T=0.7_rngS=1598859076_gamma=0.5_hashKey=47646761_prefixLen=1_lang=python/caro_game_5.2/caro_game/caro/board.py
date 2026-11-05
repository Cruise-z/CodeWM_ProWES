"""
Board representation and operations for the Caro game.

This module provides the Board class which handles the 15x15 grid
representation, including cell operations, boundary checking, and
detection of full board conditions.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player


class Board:
    """
    Represents the game board for a Caro game.
    
    The board is implemented as a 2D grid of Player objects or None values,
    where None represents an empty cell. The default size is 15x15.
    """

    def __init__(self, size: int = 15) -> None:
        """
        Initialize the board with the specified size.
        
        Args:
            size: The dimension of the square board. Must be >= 1.
            
        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size = size
        # Initialize grid with None values
        self.grid: List[List['Player | None']] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if the given coordinates are within the board boundaries.
        
        Args:
            row: Row index to check.
            col: Column index to check.
            
        Returns:
            True if both row and col are within valid boundaries, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> 'Player | None':
        """
        Get the player at the specified position, if any.
        
        Args:
            row: Row index of the cell.
            col: Column index of the cell.
            
        Returns:
            Player object if the cell is occupied, None if empty.
            
        Note:
            Caller ensures that (row, col) are valid coordinates.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """
        Check if the specified position is empty.
        
        Args:
            row: Row index of the cell.
            col: Column index of the cell.
            
        Returns:
            True if the cell is empty (None), False if occupied.
            
        Note:
            Caller ensures that (row, col) are valid coordinates.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """
        Set the player at the specified position.
        
        Args:
            row: Row index of the cell.
            col: Column index of the cell.
            player: Player to set at the cell.
            
        Note:
            Caller ensures that (row, col) are valid coordinates and
            that cell is currently empty.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """
        Check if the board is completely filled with stones.
        
        Returns:
            True if all cells are occupied, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List['Player | None']]:
        """
        Return a deep copy of the board as a 2D list.
        
        Returns:
            A new 2D list containing copies of the board's state.
        """
        # Create a shallow copy of rows, then create shallow copies of the contents
        return [row[:] for row in self.grid]