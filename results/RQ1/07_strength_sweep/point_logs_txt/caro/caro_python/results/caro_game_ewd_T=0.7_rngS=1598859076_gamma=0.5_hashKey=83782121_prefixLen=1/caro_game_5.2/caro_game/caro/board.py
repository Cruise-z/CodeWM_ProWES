"""
Board representation and operations for the Caro game.

This module provides the Board class, which manages the game state
as a grid of cells, each containing either a Player (X or O) or None.
"""

from typing import List, Optional, Tuple

from .types import Player


class Board:
    """Represents the game board for Caro.
    
    The board is a square grid of configurable size (default 15x15).
    Each cell can contain a Player (X or O) or None, representing an empty space.
    
    Attributes:
        size (int): The number of rows/columns in the board.
        grid (List[List[Optional[Player]]]): A 2D list representing the board.
    """
    
    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the given size.
        
        Args:
            size (int): The size of the board (default 15).
            
        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size: int = size
        # Initialize an empty grid with None values
        self.grid: List[List[Optional[Player]]] = [
            [None] * self.size 
            for _ in range(self.size)
        ]
        
    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the occupant of a cell.
        
        Args:
            row (int): The row coordinate.
            col (int): The column coordinate.
            
        Returns:
            Optional[Player]: The player occupying the cell or None if empty.
            
        Precondition:
            The caller ensures that (row, col) is within bounds.
        """
        return self.grid[row][col]
        
    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a cell to be occupied by a player.
        
        Args:
            row (int): The row coordinate.
            col (int): The column coordinate.
            player (Player): The player to set in the cell.
            
        Precondition:
            The caller ensures that (row, col) is within bounds.
            The caller ensures that (row, col) is currently empty.
        """
        self.grid[row][col] = player
        
    def in_bounds(self, row: int, col: int) -> bool:
        """Check whether a position (row, col) is within board boundaries.
        
        Args:
            row (int): The row coordinate.
            col (int): The column coordinate.
            
        Returns:
            bool: True if the position is valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size
        
    def is_empty(self, row: int, col: int) -> bool:
        """Check whether a cell is currently empty.
        
        Args:
            row (int): The row coordinate.
            col (int): The column coordinate.
            
        Returns:
            bool: True if the cell is None, False otherwise.
            
        Precondition:
            The caller ensures that (row, col) is within bounds.
        """
        return self.grid[row][col] is None
        
    def is_full(self) -> bool:
        """Check whether all cells on the board are occupied.
        
        Returns:
            bool: True if the board is full, False otherwise.
        """
        # Iterate through rows to see if any cell contains None
        return all(
            self.grid[row][col] is not None 
            for row in range(self.size) 
            for col in range(self.size)
        )
        
    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board grid.
        
        This method allows external code to observe the board state
        without being able to directly modify it.
        
        Returns:
            List[List[Optional[Player]]]: A copy of the board grid.
        """
        # Create new nested lists for safety (deep-copy behavior)
        return [row.copy() for row in self.grid]