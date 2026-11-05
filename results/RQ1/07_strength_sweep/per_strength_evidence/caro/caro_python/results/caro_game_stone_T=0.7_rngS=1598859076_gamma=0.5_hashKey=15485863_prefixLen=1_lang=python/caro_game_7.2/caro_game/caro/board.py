"""Board representation and operations for the Caro game."""

from typing import List,Final
from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of size x size, initially empty.
    """
    
    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.
        
        Args:
            size: The width and height of the square board. Must be >= 1.
            
        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size: Final[int] = size
        # Create empty grid filled with None values
        self.grid: Final[List[List[Player | None]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.
        
        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.
            
        Returns:
            True if (row, col) are valid coordinates, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Player | None:
        """Get the occupant of the cell at the specified coordinates.
        
        Args:
            row: The row coordinate.
            col: The column coordinate.
            
        Returns:
            The player occupying the cell, or None if it's empty.
            
        Note:
            Requires that (row, col) be in bounds. 
            Callers of this method are responsible for ensuring boundaries.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the cell at the specified coordinates is empty.
        
        Args:
            row: The row coordinate.
            col: The column coordinate.
            
        Returns:
            True if the cell is None, False otherwise.
            
        Note:
            Requires that (row, col) be in bounds.
            Callers of this method are responsible for ensuring boundaries.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player marker on the cell at the specified coordinates.
        
        Args:
            row: The row coordinate.
            col: The column coordinate.
            player: The player whose marker should be placed.
            
        Note:
            Requires that (row, col) be in bounds and that the cell is currently empty.
            Callers of this method are responsible for ensuring these conditions.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells in the board are occupied.
        
        Returns:
            True if all cells have a player marker, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.is_empty(row, col):
                    return False
        return True

    def to_matrix(self) -> List[List[Player | None]]:
        """Return a deep copy of the internal grid representation.
        
        Returns:
            A new 2D list representing the state of the board.
        """
        return [row[:] for row in self.grid]