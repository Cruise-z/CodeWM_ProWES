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
    where None represents an empty cell. The board has fixed dimensions
    and supports basic operations for game play.
    
    Attributes:
        size (int): The dimension of the square board (size x size).
        grid (List[List[Player | None]]): The underlying 2D grid representation.
    """
    
    def __init__(self, size: int = 15) -> None:
        """
        Initialize a new Board with the specified size.
        
        Args:
            size (int): The dimension of the square board. Must be >= 1.
                        Defaults to 15, consistent with canonical coordinates.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size = size
        # Initialize grid with None values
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
            Player | None: The player at the specified position, or None if empty.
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
        Set a player in a specific cell on the board.
        
        Args:
            row (int): The zero-based row index of the cell.
            col (int): The zero-based column index of the cell.
            player (Player): The player to place in the cell.
        """
        self.grid[row][col] = player
    
    def is_full(self) -> bool:
        """
        Check if all cells on the board have been occupied.
        
        Returns:
            bool: True if no cells are empty (None), False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True
    
    def to_matrix(self) -> List[List['Player | None']]:
        """
        Return a deep copy of the board's grid.
        
        This provides external code with an immutable snapshot of the board's state.
        Changes made to the returned matrix do not affect the internal grid.
        
        Returns:
            List[List[Player | None]]: A new 2D list containing copies of the board data.
        """
        return [row[:] for row in self.grid]