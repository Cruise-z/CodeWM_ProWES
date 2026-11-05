"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of specified size (default 15x15).
    Each cell can be empty (None) or occupied by a Player (X or O).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board. Must be positive.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size: int = size
        # Initialize grid with None values representing empty cells
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both row and col are within valid range [0, size).
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying a specific cell.

        Requires the cell coordinates to be valid (in_bounds).
        This method does not validate bounds; callers must ensure validity.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player who occupies the cell, or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a specific cell is empty.

        Requires the cell coordinates to be valid (in_bounds).
        This method does not validate bounds; callers must ensure validity.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty (contains None).
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a player in a specific cell.

        Requires the cell coordinates to be valid and the cell to be empty.
        This method does not validate these preconditions; callers must ensure them.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player to place in the cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if no empty cells remain, False otherwise.
        """
        return all(
            self.grid[row][col] is not None
            for row in range(self.size)
            for col in range(self.size)
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board's grid for external viewing.

        Returns:
            A new 2D list representing the board state.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]