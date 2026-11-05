"""
Board representation and operations for the Caro game.

This module provides the Board class which encapsulates the game board
representation and related operations such as checking cell validity,
setting and getting cell values, and determining if the board is full.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player

class Board:
    """
    Represents the game board for a Caro game.
    
    The board is implemented as a 2D list (matrix) where each element
    represents a cell that can either be empty (None) or occupied by
    a player (Player.X or Player.O).
    """
    
    def __init__(self, size: int = 15) -> None:
        """
        Initialize the Board with the specified size.
        
        Args:
            size: The size of the square board (defaults to 15 for standard game).
            
        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size: int = size
        # Create an empty grid of the specified size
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
            True if both row and col are valid indices for the board, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size
    
    def get_cell(self, row: int, col: int) -> 'Player | None':
        """
        Get the player occupying a specific cell.
        
        Args:
            row: The zero-based row index of the cell.
            col: The zero-based column index of the cell.
            
        Returns:
            The player occupying the cell (Player.X or Player.O) or None if empty.
            
        Note:
            Caller ensures that (row, col) are valid coordinates.
        """
        return self.grid[row][col]
    
    def is_empty(self, row: int, col: int) -> bool:
        """
        Check if a specific cell is empty.
        
        Args:
            row: The zero-based row index of the cell.
            col: The zero-based column index of the cell.
            
        Returns:
            True if the cell is empty (None), False if occupied.
            
        Note:
            Caller ensures that (row, col) are valid coordinates.
        """
        return self.grid[row][col] is None
    
    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """
        Set a player in a specific cell.
        
        Args:
            row: The zero-based row index of the cell.
            col: The zero-based column index of the cell.
            player: The player to place in the cell (Player.X or Player.O).
            
        Note:
            Caller ensures that (row, col) are valid coordinates and
            that the cell is currently empty.
        """
        self.grid[row][col] = player
    
    def is_full(self) -> bool:
        """
        Check if the board is completely filled with players.
        
        Returns:
            True if no cells are empty, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True
    
    def to_matrix(self) -> List[List['Player | None']]:
        """
        Return a deep copy of the board's grid as a 2D list.
        
        This method provides a snapshot of the board's current state
        for external observation purposes.
        
        Returns:
            A new 2D list containing copies of the board's state.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]