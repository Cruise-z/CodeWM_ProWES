"""
Board representation and operations for the CaroGame.

This module provides the Board class which encapsulates a square grid
of players or None, implementing all required board utilities for
validating moves, checking cell occupants, and determining board status.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player


class Board:
    """
    Represents the playing board for a CaroGame.
    
    A square grid of fixed size (defaults to 15x15) that tracks player positions,
    supports move validation, and determines board status (full, empty).
    """
    
    def __init__(self, size: int = 15) -> None:
        """
        Initialize a square board of given size.
        
        Args:
            size: The dimension of the square board (defaults to 15 for a standard game).
            
        Raises:
            ValueError: if size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")
        
        self.size: int = size
        # Initialize grid with None for each position
        self.grid: List[List['Player | None']] = [[None for _ in range(size)] for _ in range(size)]
    
    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if row and col positions lie within the board dimensions.
        
        Args:
            row: Row index to check.
            col: Column index to check.
            
        Returns:
            True if both row and col indexes are valid for board access.
        """
        return 0 <= row < self.size and 0 <= col < self.size
    
    def get_cell(self, row: int, col: int) -> 'Player | None':
        """
        Return the occupant at the specified position.
        
        Requires the row and col positions to already satisfy in_bounds().
        
        Args:
            row: Row index of the cell.
            col: Column index of the cell.
            
        Returns:
            Player if position is occupied, otherwise None.
        """
        return self.grid[row][col]
    
    def is_empty(self, row: int, col: int) -> bool:
        """
        Check if specified position is free (None).
        
        Requires the row and col positions to already satisfy in_bounds().
        
        Args:
            row: Row index of the cell.
            col: Column index of the cell.
            
        Returns:
            True if position is free, False if already occupied.
        """
        return self.grid[row][col] is None
    
    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """
        Assign player to specified position.
        
        Requires the row and col positions to already satisfy in_bounds()
        and be currently empty (is_empty()) prior.
        This method does not perform validation itself.
        Callers ensure pre-requisites.
        
        Args:
            row: Row index of the cell.
            col: Column index of the cell.
            player: The player to place at the cell.
        """
        self.grid[row][col] = player
        
    def is_full(self) -> bool:
        """
        Check whether all board cells are occupied.
        
        Iterates over each position to check for emptiness.
        Efficiently terminates early if any cell is free.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True
    
    def to_matrix(self) -> List[List['Player | None']]:
        """
        Return a shallow deep-copy of the board's grid.
        """
        # Create new list and inner lists so changes don't affect the internal grid
        return [row[:] for row in self.grid]