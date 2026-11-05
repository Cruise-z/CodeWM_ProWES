"""
Board representation and operations for the Caro game.

This module provides the Board class which encapsulates the game board logic,
including storage, bounds checking, cell occupancy, and game status determination.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    # This is only for type checking purposes
    from .types import Player


class Board:
    """
    Represents the game board for a Caro game.
    
    The board is implemented as a 2D grid where each cell can be empty (None)
    or occupied by a Player (X or O). The board has fixed dimensions.
    """
    
    def __init__(self, size: int = 15):
        """
        Initialize a new Board with the specified size.
        
        Args:
            size (int): The dimension of the square board. Must be >= 1.
            
        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size = size
        # Initialize grid with None values representing empty cells
        self.grid: List[List['Player | None']] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if the given coordinates are within the board boundaries.
        
        Args:
            row (int): Row index to check.
            col (int): Column index to check.
            
        Returns:
            bool: True if both row and col are within valid range [0, size).
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> 'Player | None':
        """
        Get the player occupying a specific cell on the board.
        
        Args:
            row (int): Row index of the cell.
            col (int): Column index of the cell.
            
        Returns:
            Player | None: The Player who occupies the cell, or None if empty.
            Raises IndexError if coordinates are outside the board.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell ({row}, {col}) is out of bounds")
        
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """
        Check if a specific cell on the board is empty.
        
        Args:
            row (int): Row index of the cell.
            col (int): Column index of the cell.
            
        Returns:
            bool: True if the cell is empty (None), False otherwise.
            Raises IndexError if coordinates are outside the board.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """
        Place a player's marker in a specific cell on the board.
        
        Args:
            row (int): Row index of the cell.
            col (int): Column index of the cell.
            player (Player): The player placing their marker.
            
        Raises:
            IndexError: If coordinates are outside the board.
            ValueError: If the cell is already occupied.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell ({row}, {col}) is out of bounds")
        
        if not self.is_empty(row, col):
            raise ValueError(f"Cell ({row}, {col}) is already occupied")
        
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """
        Check whether all cells on the board have been filled.
        
        Returns:
            bool: True if no cells are empty (None), False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.is_empty(row, col):
                    return False
        return True

    def to_matrix(self) -> List[List['Player | None']]:
        """
        Return a deep copy of the board's grid as a 2D list.
        
        This method provides read-only access to the board's current state,
        making it suitable for inspection or rendering without affecting the internal state.
        
        Returns:
            list[list[Player | None]]: A new 2D list containing copies of board data.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]