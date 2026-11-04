"""
Board representation and operations for the Caro game.

This module provides the Board class which encapsulates the game board logic,
including storage, bounds checking, cell state management, and victory condition
detection. The board is represented as a square grid of Player objects or None.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player


class Board:
    """
    Represents the game board for a Caro game.
    
    The board is implemented as a square grid of Player objects or None,
    where None indicates an empty cell. The board maintains its own dimensions
    and supports various operations for game state manipulation.
    """
    
    def __init__(self, size: int = 15) -> None:
        """
        Initialize a new Board with the specified size.
        
        Args:
            size: The dimension of the square board (defaults to 15 for standard game).
                  Must be a positive integer.
                  
        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size: int = size
        # Create empty grid with None values
        self.grid: List[List['Player | None']] = [
            [None for _ in range(size)] for _ in range(size)
        ]
    
    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if the given coordinates are within the board boundaries.
        
        Args:
            row: The zero-based row index to check.
            col: The zero-based column index to check.
            
        Returns:
            True if both row and col are within valid range [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size
    
    def get_cell(self, row: int, col: int) -> 'Player | None':
        """
        Get the contents of the cell at the specified coordinates.
        
        Args:
            row: The zero-based row index of the cell.
            col: The zero-based column index of the cell.
            
        Returns:
            The Player occupying the cell or None if the cell is empty.
            Caller ensures coordinates are valid (in_bounds).
            
        Note:
            This method does NOT perform boundary checks. The caller must ensure
            that (row, col) are valid coordinates using `in_bounds` prior to calling.
        """
        return self.grid[row][col]
    
    def is_empty(self, row: int, col: int) -> bool:
        """
        Check whether the cell at the specified coordinates is empty.
        
        Args:
            row: The zero-based row index of the cell.
            col: The zero-based column index of the cell.
            
        Returns:
            True if the cell contains None (is empty), False if it's occupied.
            Caller ensures coordinates are valid (in_bounds).
            
        Note:
            This method does NOT perform boundary checks. The caller must ensure
            that (row, col) are valid coordinates using `in_bounds` prior to calling.
        """
        return self.grid[row][col] is None
    
    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """
        Place a player marker in the specified cell.
        
        Args:
            row: The zero-based row index of the cell.
            col: The zero-based column index of the cell.
            player: The Player to place at the specified position.
            
        Note:
            This method does NOT perform boundary or empty checks. The caller
            must ensure that (row, col) are valid (in_bounds) and unoccupied 
            (is_empty) prior to calling.
        """
        self.grid[row][col] = player
    
    def is_full(self) -> bool:
        """
        Check whether all cells on the board have been occupied.
        
        Returns:
            True if no cell contains None (all cells are filled), False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True
    
    def to_matrix(self) -> List[List['Player | None']]:
        """
        Return a deep copy of the board's internal grid representation.
        
        This provides external code a snapshot of the board's current state without
        giving direct access to modify the internal grid.
        
        Returns:
            A new two-dimensional list containing copies of the board's state.
        """
        # Create a shallow copy of rows, then create copies of inner lists
        return [row[:] for row in self.grid]