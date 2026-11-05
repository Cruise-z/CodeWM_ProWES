"""
Board representation and operations for the Caro game.

This module provides the Board class which handles the 15x15 grid structure,
cell access, boundary checking, and game state detection.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player

class Board:
    """
    Represents the game board for a Caro (Gomoku) game.
    
    The board is implemented as a 2D grid of Player objects or None,
    representing stones placed by players or empty spaces respectively.
    """
    
    def __init__(self, size: int = 15) -> None:
        """
        Initialize a square board of the specified size.
        
        Args:
            size: The dimension of the square board (defaults to 15 for standard Gomoku)
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size = size
        # Create an empty grid with None for each position
        self.grid: List[List['Player | None']] = [
            [None for _ in range(size)] for _ in range(size)
        ]
    
    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if the given coordinates are within the board boundaries.
        
        Args:
            row: The row index to check
            col: The column index to check
            
        Returns:
            True if both row and col are valid indices, False otherwise
        """
        return 0 <= row < self.size and 0 <= col < self.size
    
    def get_cell(self, row: int, col: int) -> 'Player | None':
        """
        Get the player at the specified position or None if empty.
        
        Args:
            row: The row index
            col: The column index
            
        Returns:
            Player object if position is occupied, None if empty
            
        Raises:
            IndexError: if row or col is out of bounds
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell ({row}, {col}) is out of bounds")
        
        return self.grid[row][col]
    
    def is_empty(self, row: int, col: int) -> bool:
        """
        Check if the specified position is empty.
        
        Args:
            row: The row index
            col: The column index
            
        Returns:
            True if position is empty (None), False if occupied
        """
        return self.get_cell(row, col) is None
    
    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """
        Place a player's stone at the specified position.
        
        Args:
            row: The row index where to place the stone
            col: The column index where to place the stone
            player: The player whose stone is being placed
            
        Raises:
            IndexError: if row or col is out of bounds
            ValueError: if position is already occupied
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell ({row}, {col}) is out of bounds")
        
        if not self.is_empty(row, col):
            raise ValueError(f"Cell ({row}, {col}) is already occupied")
        
        self.grid[row][col] = player
    
    def is_full(self) -> bool:
        """
        Check if all positions on the board are occupied.
        
        Returns:
            True if board is completely full, False otherwise
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.is_empty(row, col):
                    return False
        return True
    
    def to_matrix(self) -> List[List['Player | None']]:
        """
        Return a deep copy of the board's grid.
        
        This provides a snapshot of the current game board that can be 
        examined without affecting the internal state.
        
        Returns:
            A new 2D list containing copies of the board's state
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]