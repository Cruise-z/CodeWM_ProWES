"""Board representation and operations for the Caro game.

This module provides the Board class which handles the 15x15 grid structure
and all operations related to cell access, bounds checking, and occupancy.
"""

from typing import List, Optional, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player

class Board:
    """Represents the game board for Caro.

    The board is a square grid of size x size, initialized with None values
    indicating empty cells. Players can place their stones on empty cells.
    
    Attributes:
        size: The dimension of the square board (default is 15).
        grid: A 2D list representing the board state.
    """
    
    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.
        
        Args:
            size: The size of the square board (must be >= 1).
            
        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
            
        self.size: int = size
        # Initialize grid with None values representing empty cells
        self.grid: List[List[Optional['Player']]] = [
            [None for _ in range(size)] for _ in range(size)
        ]
        
    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.
        
        Args:
            row: The row index to check.
            col: The column index to check.
            
        Returns:
            True if both row and col are within valid range [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size
        
    def get_cell(self, row: int, col: int) -> Optional['Player']:
        """Get the player occupying the specified cell.
        
        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            
        Returns:
            The player occupying the cell or None if empty.
            
        Note:
            Caller must ensure that row and col are within bounds.
        """
        return self.grid[row][col]
        
    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.
        
        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            
        Returns:
            True if the cell is empty (contains None), False otherwise.
            
        Note:
            Caller must ensure that row and col are within bounds.
        """
        return self.grid[row][col] is None
        
    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """Set the specified cell to be occupied by the given player.
        
        Args:
            row: The row index of the cell to set.
            col: The column index of the cell to set.
            player: The player who occupies this cell.
            
        Note:
            Caller must ensure that row and col are within bounds and the cell is empty.
        """
        self.grid[row][col] = player
        
    def is_full(self) -> bool:
        """Check if the board is completely filled with players' stones.
        
        Returns:
            True if no cells contain None, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True
        
    def to_matrix(self) -> List[List[Optional['Player']]]:
        """Return a deep copy of the board grid.
        
        Returns:
            A new 2D list with the same content as the internal grid.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]