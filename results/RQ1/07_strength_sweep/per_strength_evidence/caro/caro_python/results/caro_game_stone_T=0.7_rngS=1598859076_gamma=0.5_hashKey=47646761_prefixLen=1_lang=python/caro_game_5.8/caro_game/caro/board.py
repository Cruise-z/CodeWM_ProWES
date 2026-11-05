"""
Board representation and operations for the Caro game.

This module provides the Board class which encapsulates the game board logic,
including board management, cell operations, and boundary checking.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player

class Board:
    """
    Represents the game board for a Caro (Gomoku) game.
    
    The board is implemented as a 2D grid of Player enums or None,
    where None represents an empty cell. The board size is fixed
    and defaults to 15x15 as per the canonical specification.
    """
    
    def __init__(self, size: int = 15) -> None:
        """
        Initialize a new Board with the specified size.
        
        Args:
            size (int): The size of the square board. Must be >= 1.
            
        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size: int = size
        # Initialize grid with None values representing empty cells
        self.grid: List[List['Player | None']] = [
            [None for _ in range(size)] for _ in range(size)
        ]
    
    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if the given coordinates are within the board boundaries.
        
        Args:
            row (int): Row index to check.
            col (int): Column index to check.
            
        Returns:
            bool: True if both row and col are within valid bounds, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size
    
    def get_cell(self, row: int, col: int) -> 'Player | None':
        """
        Get the player occupying a specific cell on the board.
        
        Requires that the cell coordinates are valid (checked via in_bounds).
        
        Args:
            row (int): Row index of the cell.
            col (int): Column index of the cell.
            
        Returns:
            Player | None: The player occupying the cell, or None if empty.
        """
        return self.grid[row][col]
    
    def is_empty(self, row: int, col: int) -> bool:
        """
        Check if a specific cell on the board is empty.
        
        Requires that the cell coordinates are valid (checked via in_bounds).
        
        Args:
            row (int): Row index of the cell.
            col (int): Column index of the cell.
            
        Returns:
            bool: True if the cell is empty (None), False otherwise.
        """
        return self.grid[row][col] is None
    
    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """
        Set a player to occupy a specific cell on the board.
        
        Requires that the cell coordinates are valid and the cell is empty.
        This method directly mutates internal state.
        
        Args:
            row (int): Row index of the cell to set.
            col (int): Column index of the cell to set.
            player (Player): The player to place on the cell.
        """
        self.grid[row][col] = player
    
    def is_full(self) -> bool:
        """
        Check if the board has no empty spaces remaining.
        
        Returns:
            bool: True if all cells are occupied, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True
    
    def to_matrix(self) -> List[List['Player | None']]:
        """
        Return a deep copy of the board's grid as a 2D list.
        
        This provides an immutable snapshot of the board for external observation.
        
        Returns:
            list[list[Player | None]]: A new 2D list containing current board state.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]