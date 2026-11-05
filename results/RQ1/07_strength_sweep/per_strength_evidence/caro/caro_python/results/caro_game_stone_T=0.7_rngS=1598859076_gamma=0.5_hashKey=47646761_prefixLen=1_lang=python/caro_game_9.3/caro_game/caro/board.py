"""
Board representation and operations for the CaroGame.

This module provides the Board class which encapsulates a square grid
of players or None, along with methods for checking bounds, cell 
occupancy, and determining if the board is full.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player


class Board:
    """
    Represents the game board for a CaroGame.
    
    A square grid of fixed size (defaults to 15x15) that tracks
    player positions and supports basic board manipulation and
    validation operations.
    """
    
    def __init__(self, size: int = 15) -> None:
        """
        Initialize a Board with the specified size.
        
        Args:
            size (int): The dimension of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")
        
        self.size: int = size
        # Create empty grid with None for each position
        self.grid: List[List['Player | None']] = [
            [None for _ in range(size)] for _ in range(size)
        ]
    
    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if row and column coordinates are within board bounds.
        
        Args:
            row (int): Row index to check.
            col (int): Column index to check.
            
        Returns:
            bool: True if both row and col are valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size
    
    def get_cell(self, row: int, col: int) -> 'Player | None':
        """
        Get the player at the specified position.
        
        Requires that (row, col) are in bounds.
        This method does not perform boundary checks.
        Callers of this should have already called in_bounds().
        
        Args:
            row (int): Row index.
            col (int): Column index.
            
        Returns:
            Player | None: The player at the cell, or None if unoccupied.
        """
        return self.grid[row][col]
    
    def is_empty(self, row: int, col: int) -> bool:
        """
        Check if the cell at the specified position is empty.
        
        Requires that (row, col) are in bounds.
        This method does not perform boundary checks.
        Callers of this should have already called in_bounds().
        
        Args:
            row (int): Row index.
            col (int): Column index.
            
        Returns:
            bool: True if the cell is occupied(None), False if not.
        """
        return self.grid[row][col] is None
    
    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """
        Assign player to cell, if valid.
        Requires that (row, col) are in bounds and are empty.
        This method does not perform validation directly.
        Callers of these functions should have checked in_bounds() and is_empty().
        
        Args:
            row (int): Row index.
            col (int): Column index.
            player (Player): Which player to assign the cell to.
        """
        self.grid[row][col] = player
        
    def is_full(self) -> bool:
        """
        Check if board has no spaces available.
        Iterates all positions and looks for a None value.
        If none are found, it's full.
        Note: Is inefficient for very sparse grids but suits the small board size.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True
    
    def to_matrix(self) -> List[List['Player | None']]:
        """
        Return a shallow deep-copy of the internal grid as a nested list.
        This allows external observation of the board without direct mutation.
        """
        # Create new list and populate with deep-copied rows
        return [row[:] for row in self.grid]