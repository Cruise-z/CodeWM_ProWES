"""Board representation and operations for the Caro game."""

from typing import List, Optional

from caro.types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of configurable size (default 15x15).
    Each cell can be empty (None) or occupied by a Player (X or O).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the specified size.

        Args:
            size: The dimension of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size = size
        # Initialize grid with None values representing empty cells
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if both row and col are within valid range [0, size).
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying a cell, assuming it's in bounds.

        Args:
            row: Row index.
            col: Column index.

        Returns:
            Player who occupies the cell or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell is empty, assuming it's in bounds.

        Args:
            row: Row index.
            col: Column index.

        Returns:
            True if the cell is empty (None).
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a cell to be occupied by the specified player.

        Args:
            row: Row index.
            col: Column index.
            player: The player to place on the cell.

        Raises:
            IndexError: If coordinates are out of bounds.
            ValueError: If cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Coordinates ({row}, {col}) out of bounds")
        
        if not self.is_empty(row, col):
            raise ValueError(f"Cell ({row}, {col}) is not empty")
        
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if no cell is empty (None).
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board's grid as a list of lists.

        Returns:
            A new list of lists representing the current board state.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]