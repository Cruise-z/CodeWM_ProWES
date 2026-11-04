"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of the specified size, initially filled with None values
    representing empty cells. Players can occupy cells with their stones.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the specified size.

        Args:
            size: The dimension of the square board (defaults to 15).

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size = size
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both row and col are within valid bounds (0 <= row < size and 0 <= col < size).
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying a specific cell.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player occupying the cell, or None if the cell is empty.

        Note:
            Caller ensures that (row, col) are valid coordinates (in_bounds check).
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a specific cell is empty.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty (None), False otherwise.

        Note:
            Caller ensures that (row, col) are valid coordinates (in_bounds check).
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a player to occupy a specific cell.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player to place on the cell.

        Note:
            Caller ensures that (row, col) are valid coordinates (in_bounds check)
            and that the cell is currently empty (is_empty check).
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Determine if all cells on the board are occupied.

        Returns:
            True if no cells are empty (None), False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board's grid as a list of lists.

        Returns:
            A new list of lists representing the current state of the board.
        """
        return [row[:] for row in self.grid]