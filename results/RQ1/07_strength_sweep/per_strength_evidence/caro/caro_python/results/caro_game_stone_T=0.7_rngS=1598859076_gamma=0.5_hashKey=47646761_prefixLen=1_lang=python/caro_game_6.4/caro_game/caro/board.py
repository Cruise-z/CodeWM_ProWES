"""
Board representation and operations for the Caro game.

This module provides the Board class which encapsulates the game board logic,
including board size, cell management, boundary checking, and game state detection.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player


class Board:
    """
    Represents the game board for a Caro (Gomoku) game.
    
    The board is implemented as a 2D grid of Player objects or None,
    representing occupied cells and empty spaces respectively.
    
    Attributes:
        size (int): The dimension of the square board (size x size).
        grid (List[List[Player | None]]): The underlying 2D grid representation.
    """
    
    def __init__(self, size: int = 15):
        """
        Initialize a new Board with the specified size.
        
        Args:
            size (int): The dimension of the square board (defaults to 15 for standard Gomoku)
                       Must be greater than or equal to 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size = size
        # Initialize the grid with None values, indicating empty cells
        self.grid: List[List['Player | None']] = [
            [None for _ in range(size)] for _ in range(size)
        ]
    
    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if the given coordinates are within the board boundaries.
        
        Args:
            row (int): Row index to check
            col (int): Column index to check
            
        Returns:
            bool: True if both row and col are valid indices for the board, False otherwise
        """
        return 0 <= row < self.size and 0 <= col < self.size
    
    def get_cell(self, row: int, col: int) -> 'Player | None':
        """
        Get the player occupying a specific cell on the board.
        
        Args:
            row (int): Row index of the cell
            col (int): Column index of the cell
            
        Returns:
            Player | None: The player occupying the cell, or None if unoccupied
            
        Note:
            Caller ensures that (row, col) are valid board coordinates.
        """
        return self.grid[row][col]
    
    def is_empty(self, row: int, col: int) -> bool:
        """
        Check if a specific cell on the board is empty.
        
        Args:
            row (int): Row index of the cell
            col (int): Column index of the cell
            
        Returns:
            bool: True if the cell is empty (None), False if occupied
          
        Note:
            Caller ensures that (row, col) are valid board coordinates.
        """
        return self.grid[row][col] is None
    
    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """
        Set a player at the specified position on the board.
        
        Args:
            row (int): Row index of the cell to set
            col (int): Column index of the cell to set
            player (Player): The player to place at the specified position
            
        Note:
            Caller ensures that (row, col) are valid board coordinates and
            that the cell is currently empty.
        """
        self.grid[row][col] = player
    
    def is_full(self) -> bool:
        """
        Check if all cells on the board have been occupied.
        
        Returns:
            bool: True if none of the board cells are empty, False otherwise
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True
    
    def to_matrix(self) -> List[List['Player | None']]:
        """
        Return a deep copy of the board's internal grid representation.
        
        This method provides external code access to board's current state
        while preventing modification of the internal grid.
        
        Returns:
            List[List[Player | None]]: A new 2D list containing current board state
        """
        # Create a shallow copy of the rows, then create shallow copies
        # for each individual list (the elements themselves aren't copied since
        # we are working with immutable objects - None or Player enums)
        return [row[:] for row in self.grid]