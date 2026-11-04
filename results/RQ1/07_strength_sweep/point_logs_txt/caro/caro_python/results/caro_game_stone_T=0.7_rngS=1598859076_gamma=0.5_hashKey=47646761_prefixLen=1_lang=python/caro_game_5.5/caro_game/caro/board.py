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
    
    The board is implemented as a 2D list (matrix) where each cell can
    hold a Player (either X or O) or None to indicate an empty cell.
    """
    
    def __init__(self, size: int = 15) -> None:
        """
        Initialize a new Board with the specified size.
        
        Args:
            size (int): The size of the square board. Must be >= 1.
                        Defaults to 15 for standard Gomoku.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size: int = size
        # Create an empty grid with None values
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
            bool: True if both row and col are within valid boundaries,
                   False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size
    
    def get_cell(self, row: int, col: int) -> 'Player | None':
        """
        Get the player at the specified position on the board.
        
        Args:
            row (int): Row index of the cell.
            col (int): Column index of the cell.
            
        Returns:
            Player | None: The player occupying the cell, or None if empty.
        """
        return self.grid[row][col]
    
    def is_empty(self, row: int, col: int) -> bool:
        """
        Check if the specified position is empty.
        
        Args:
            row (int): Row index of the cell.
            col (int): Column index of the cell.
            
        Returns:
            bool: True if the cell is empty (None), False otherwise.
        """
        return self.grid[row][col] is None
    
    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """
        Set the player at the specified position on the board.
        
        Args:
            row (int): Row index of the cell.
            col (int): Column index of the cell.
            player (Player): The player to place at the specified position.
        """
        self.grid[row][col] = player
    
    def is_full(self) -> bool:
        """
        Check if the board has no empty spaces.
        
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
        
        This method provides a safe way to access the internal state of the board
        for external observation purposes.
        
        Returns:
            list[list[Player | None]]: A new 2D list containing copies of the board's state.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]