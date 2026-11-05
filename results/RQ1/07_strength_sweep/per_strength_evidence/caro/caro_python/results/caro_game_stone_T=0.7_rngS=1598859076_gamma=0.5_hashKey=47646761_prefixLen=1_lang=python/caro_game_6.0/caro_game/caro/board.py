"""
Board representation and operations for the Caro game.

This module provides the Board class which handles the 15x15 grid
representation, including cell operations, boundary checking, and
detection of full boards.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player


class Board:
    """
    Represents the game board for a Caro game.
    
    The board is implemented as a 2D grid of Player objects or None,
    where None indicates an empty cell. The default size is 15x15.
    
    Attributes:
        size (int): The size of the square board (default 15).
        grid (List[List[Player | None]]): The 2D list representing the board.
    """
    
    def __init__(self, size: int = 15) -> None:
        """
        Initialize a new Board with the specified size.
        
        Args:
            size (int): The size of the square board (default 15). Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")
        
        self.size = size
        # Create empty grid with None values
        self.grid: List[List['Player | None']] = [
            [None for _ in range(size)] for _ in range(size)
        ]
    
    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if the given coordinates are within the board boundaries.
        
        Args:
            row (int): Row coordinate to check.
            col (int): Column coordinate to check.
            
        Returns:
            bool: True if both row and col are within valid boundaries, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size
    
    def get_cell(self, row: int, col: int) -> 'Player | None':
        """
        Get the player at the specified position on the board.
        
        This method requires that the row and column are valid (in bounds);
        callers are responsible for validating coordinates before calling.
        
        Args:
            row (int): Row index of the cell to retrieve.
            col (int): Column index of the cell to retrieve.
            
        Returns:
            Player | None: The player at the specified position, or None if empty.
        """
        return self.grid[row][col]
    
    def is_empty(self, row: int, col: int) -> bool:
        """
        Check if the cell at the specified position is empty.
        
        This method requires that the row and column are valid (in bounds);
        callers are responsible for validating coordinates before calling.
        
        Args:
            row (int): Row index of the cell to check.
            col (int): Column index of the cell to check.
            
        Returns:
            bool: True if the cell is empty (None), False if occupied.
        """
        return self.grid[row][col] is None
    
    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """
        Set the player at the specified position on the board.
        
        This method requires that the row and column are valid (in bounds)
        and that the cell is empty; callers are responsible for validating
        these prerequisites before calling.
        
        Args:
            row (int): Row index of the cell to set.
            col (int): Column index of the cell to set.
            player (Player): The player to place at the specified position.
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
                if self.grid[row][col] is None:
                    return False
        return True
    
    def to_matrix(self) -> List[List['Player | None']]:
        """
        Return a deep copy of the board's grid as a 2D list.
        
        This provides a snapshot of the board that can safely be inspected
        and modified without affecting the internal grid.
        
        Returns:
            List[List[Player | None]]: A new 2D list containing board data.
        """
        # Create new matrix with the same content
        return [row[:] for row in self.grid]