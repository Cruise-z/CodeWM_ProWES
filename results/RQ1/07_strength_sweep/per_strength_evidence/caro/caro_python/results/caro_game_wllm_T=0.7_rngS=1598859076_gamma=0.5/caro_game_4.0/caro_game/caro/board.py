"""Board representation and operations for the Caro game."""

from typing import List, Final
from .types import Player


class Board:
    """Represents the game board as a square grid.

    The board is initialized with a specified size (default 15x15) and
    contains cells that can be either None (empty) or a Player (occupied).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board (size x size). Must be >= 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size: Final[int] = size
        # Initialize the grid with None values (empty cells)
        self.grid: List[List[Player | None]] = [[None for _ in range(size)] for _ in range(size)]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the coordinates are valid (within bounds), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Player | None:
        """Get the player occupying the specified cell.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            The Player occupying the cell, or None if the cell is empty.
            Assumes coordinates are valid (checked by caller).

        Raises:
            IndexError: If the coordinates are out of bounds (violates contract).
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell coordinates out of bounds")
        
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified cell to be occupied by the given player.

        Args:
            row: The row index.
            col: The column index.
            player: The player who will occupy the cell.

        Raises:
            IndexError: If the coordinates are out of bounds (violates contract).
            ValueError: If the cell is not empty (violates contract).
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell coordinates out of bounds")
        
        if not self.is_empty(row, col):
            raise ValueError("Cannot set a cell that is not empty")
        
        self.grid[row][col] = player

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty (contains None).

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the cell is empty (None), False otherwise.
            Assumes coordinates are valid (checked by caller).

        Raises:
            IndexError: If the coordinates are out of bounds (violates contract).
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell coordinates out of bounds")
        
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.is_empty(row, col):
                    return False
        return True

    def to_matrix(self) -> List[List[Player | None]]:
        """Create a deep copy of the board's internal grid.

        Returns:
            A new 2D list representing the board state.
        """
        # Create a deep copy of the grid to prevent external modifications
        return [row[:] for row in self.grid]