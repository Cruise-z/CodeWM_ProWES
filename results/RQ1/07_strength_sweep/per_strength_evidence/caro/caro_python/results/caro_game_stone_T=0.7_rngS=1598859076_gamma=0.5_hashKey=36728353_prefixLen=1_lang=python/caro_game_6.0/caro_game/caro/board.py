"""Board representation and operations for Caro game."""

from typing import List, Optional, cast

from .types import Player


class Board:
    """Board representation for Caro game.

    A 15x15 grid by default, with bounds checking and cell state management.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a square board of given size.

        Args:
            size: Grid size; must be positive integer.

        Raises:
            ValueError: If size is not a positive integer.
        """
        if size < 1:
            raise ValueError("Board size must be a positive integer.")
        
        self.size: int = size
        # Initialize board with None values
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the position (row, col) is within the board boundaries.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if both indices are within valid ranges [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player who occupies a given cell.

        Args:
            row: Row index (0-based).
            col: Column index (0-based).

        Returns:
            Player occupying the specified cell, or None if unoccupied.

        Raises:
            IndexError: If the row or col is out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell ({row}, {col}) is out of bounds for board of size {self.size}")
        
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a given cell is empty.

        Args:
            row: Row index (0-based).
            col: Column index (0-based).

        Returns:
            True if cell is None (unoccupied), False otherwise.

        Raises:
            IndexError: If the row or col is out of bounds.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player in an occupied or vacant cell.

        Args:
            row: Row index (0-based).
            col: Column index (0-based).
            player: Player to place on this cell.

        Raises:
            IndexError: If the row or col is out of bounds.
            ValueError: If the position is already occupied.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell ({row}, {col}) is out of bounds for board of size {self.size}")
        
        if not self.is_empty(row, col):
            raise ValueError(f"Cannot set cell ({row}, {col}): already occupied")
        
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if all cells are non-empty, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.is_empty(row, col):
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board grid.

        This allows external clients, like the Game or Test modules, 
        to obtain the current board content without directly mutating internal state.

        Returns:
            A new list of lists containing player identifiers or None.
        """
        return [row[:] for row in self.grid]