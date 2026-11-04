"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board as a 2D grid.

    The board is initialized as a square grid of a specified size with all cells
    set to None, indicating they are empty. Cells are accessed by zero-based
    row and column indices.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board. Must be >= 1.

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
        """Check if a position (row, col) is within the board boundaries.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if both row and col are within valid range [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying a specific cell.

        This method assumes the coordinates are within bounds and should only be
        called after checking in_bounds().

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            The Player occupying the cell or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a specific cell is empty.

        This method assumes the coordinates are within bounds and should only be
        called after checking in_bounds().

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            True if the cell is None (empty), False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a player at a specific cell.

        This method assumes the coordinates are within bounds and that the cell
        is currently empty (checked by the caller).

        Args:
            row: Row index of the cell.
            col: Column index of the cell.
            player: The player to place at the cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if no cell contains None, False otherwise.
        """
        return all(
            self.grid[row][col] is not None
            for row in range(self.size)
            for col in range(self.size)
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board's grid.

        Returns:
            A new 2D list containing copies of the board state.
        """
        return [row[:] for row in self.grid]