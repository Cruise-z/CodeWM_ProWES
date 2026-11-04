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
    Represents the game board for a Caro (Five in a Row) game.
    
    The board is implemented as a 2D grid of Player objects or None,
    indicating occupied cells or empty spaces respectively.
    
    Attributes:
        size (int): The dimension of the square board (15 for default).
        grid (List[List[Player | None]]): The 2D list representing the board.
    """
    
    def __init__(self, size: int = 15) -> None:
        """
        Initialize a new Board with the specified size.
        
        Args:
            size (int): The size of the board (defaults to 15 for a standard game).
            
        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size = size
        # Initialize the grid with None (indicating empty cells)
        self.grid: List[List['Player | None']] = [
            [None for _ in range(size)] for _ in range(size)
        ]
    
    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if the given coordinates are within the board boundaries.
        
        Args:
            row (int): The zero-based row index to check.
            col (int): The zero-based column index to check.
            
        Returns:
            bool: True if both row and col are within valid boundaries, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size
    
    def get_cell(self, row: int, col: int) -> 'Player | None':
        """
        Get the player occupying a specific cell on the board.
        
        Args:
            row (int): The zero-based row index of the cell.
            col (int): The zero-based column index of the cell.
            
        Returns:
            Player | None: The player at the specified position, or None if unoccupied.
        """
        return self.grid[row][col]
    
    def is_empty(self, row: int, col: int) -> bool:
        """
        Check if a specific cell on the board is empty.
        
        Args:
            row (int): The zero-based row index of the cell.
            col (int): The zero-based column index of the cell.
            
        Returns:
            bool: True if the cell is empty (None), False if occupied.
        """
        return self.grid[row][col] is None
    
    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """
        Set a player at the specified position on the board.
        
        Args:
            row (int): The zero-based row index of the cell.
            col (int): The zero-based column index of the cell.
            player (Player): The player to place on the board.
        """
        self.grid[row][col] = player
        
    def is_full(self) -> bool:
        """
        Check if the board is completely full (no empty cells left).
        
        Returns:
            bool: True if all cells are occupied, False if any cell is empty.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.is_empty(row, col):
                    return False
        return True
    
    def to_matrix(self) -> List[List['Player | None']]:
        """
        Return a deep copy of the board's grid as a 2D list.
        
        This method provides a snapshot of the board's current state for external observation.
        Changes made to the returned matrix do not affect the internal board.
        
        Returns:
            List[List[Player | None]]: A deep copy of the board's grid.
        """
        # Create and return a shallow copy of the grid
        return [row[:] for row in self.grid]