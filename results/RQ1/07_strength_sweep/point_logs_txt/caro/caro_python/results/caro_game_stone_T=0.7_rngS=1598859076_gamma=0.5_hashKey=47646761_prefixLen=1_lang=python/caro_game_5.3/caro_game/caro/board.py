"""
Board representation and operations for the Caro game.

This module provides the Board class which encapsulates the game board
state and provides methods for board manipulation and querying.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player


class Board:
    """
    Represents the game board for a Caro (Gomoku) game.
    
    The board is implemented as a 2D list where each cell can either be
    None (empty) or contain a Player (occupied).
    """
    
    def __init__(self, size: int = 15) -> None:
        """
        Initialize the board with the specified size.
        
        Args:
            size (int): The size of the square board. Must be >= 1.
            
        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")
        
        self.size = size
        # Initialize empty grid with None values
        self.grid: List[List['Player | None']] = [
            [None for _ in range(size)] for _ in range(size)
        ]
    
    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if the given coordinates are within the board bounds.
        
        Args:
            row (int): Row index to check.
            col (int): Column index to check.
            
        Returns:
            bool: True if both row and col are within valid bounds, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size
    
    def get_cell(self, row: int, col: int) -> 'Player | None':
        """
        Get the player occupying a specific cell.
        
        Args:
            row (int): Row index of the cell.
            col (int): Column index of the cell.
            
        Returns:
            Player | None: The player occupying the cell, or None if empty.
            
        Note:
            Caller ensures coordinates are valid (in_bounds check).
        """
        return self.grid[row][col]
    
    def is_empty(self, row: int, col: int) -> bool:
        """
        Check if a specific cell is empty.
        
        Args:
            row (int): Row index of the cell.
            col (int): Column index of the cell.
            
        Returns:
            bool: True if the cell is empty (None), False otherwise.
            
        Note:
            Caller ensures coordinates are valid (in_bounds check).
        """
        return self.grid[row][col] is None
    
    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """
        Set a player in a specific cell.
        
        Args:
            row (int): Row index of the cell.
            col (int): Column index of the cell.
            player (Player): The player to place in the cell.
            
        Note:
            Caller ensures coordinates are valid and cell is empty.
        """
        self.grid[row][col] = player
    
    def is_full(self) -> bool:
        """
        Check if the board is completely full.
        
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
        Return a deep copy of the board's grid.
        
        Returns:
            list[list[Player | None]]: A new 2D list containing current board state.
        """
        # Create a shallow copy of rows, then create copies of the contents
        return [row[:] for row in self.grid]