"""Board representation and operations for the Caro game."""

from typing import List, Optional, final

from .types import Player


@final
class Board:
    """Represents the game board for Caro.
    
    The board is a square grid of size x size, where each cell can be empty
    (represented by None) or contain a Player (X or O).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new Caro board with the specified size.
        
        Args:
            size: The size of the square board (default is 15).
            
        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self._size: int = size
        self._grid: List[List[Optional[Player]]] = [[None] * size for _ in range(size)]

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at the specified coordinates.
        
        Args:
            row: The row coordinate.
            col: The column coordinate.
            
        Returns:
            The player at the specified coordinates, or None if the cell is empty.
            
        Raises:
            IndexError: If the row or col is out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell ({row}, {col}) is out of bounds for board of size {self._size}")
        return self._grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player at the specified coordinates.
        
        Args:
            row: The row coordinate.
            col: The column coordinate.
            player: The player to place on the board.
            
        Raises:
            IndexError: If the row or col is out of bounds.
            ValueError: If the cell is already occupied.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell ({row}, {col}) is out of bounds for board of size {self._size}")
        if not self.is_empty(row, col):
            raise ValueError(f"Cannot set cell ({row}, {col}) because it's already occupied")
        self._grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the specified coordinates are within the board boundaries.
        
        Args:
            row: The row coordinate.
            col: The column coordinate.
            
        Returns:
            True if the coordinates are within the board, False otherwise.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.
        
        Args:
            row: The row coordinate.
            col: The column coordinate.
            
        Returns:
            True if the specified cell contains None, False otherwise.
            
        Raises:
            IndexError: If the row or col is out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell ({row}, {col}) is out of bounds for board of size {self._size}")
        return self._grid[row][col] is None

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.
        
        Returns:
            True if all cells are occupied, False otherwise.
        """
        return all(cell is not None for row in self._grid for cell in row)

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board matrix for external viewing.
        
        Returns:
            A new list of lists representing the board state.
        """
        return [row[:] for row in self._grid]

    @property
    def size(self) -> int:
        """Get the size of the board."""
        return self._size