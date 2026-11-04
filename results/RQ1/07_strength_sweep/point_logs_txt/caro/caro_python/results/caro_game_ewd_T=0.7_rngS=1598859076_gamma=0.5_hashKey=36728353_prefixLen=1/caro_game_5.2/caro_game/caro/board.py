"""Board representation and operations for the Caro game."""

from typing import List, Optional, overload

from .types import Player


class Board:
    """Represents the game board for a Caro game."""

    def __init__(self, size: int = 15) -> None:
        """Initialize a new square board of the specified size.

        Args:
            size: The width and height of the square board (default is 15).
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size = size
        self.grid: List[List[Optional[Player]]] = [[None] * size for _ in range(size)]

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player who occupies a given cell.

        Args:
            row: The row coordinate.
            col: The column coordinate.

        Returns:
            The player who owns the cell or None if unoccupied.

        Raises:
            IndexError: If the row or col is out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell ({row}, {col}) is out of bounds")
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player who owns a given cell.

        Args:
            row: The row coordinate.
            col: The column coordinate.
            player: The player who owns the cell.

        Raises:
            IndexError: If the row or col is out of bounds.
            ValueError: If the cell is already occupied.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell ({row}, {col}) is out of bounds")
        if not self.is_empty(row, col):
            raise ValueError(f"Cannot set cell ({row}, {col}) because it's already occupied")
        
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a given position is within the board dimensions.

        Args:
            row: The row coordinate.
            col: The column coordinate.

        Returns:
            True if the position is valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a given cell is empty.

        Args:
            row: The row coordinate.
            col: The column coordinate.

        Returns:
            True if the cell contains None (unoccupied), False otherwise.
        """
        if not self.in_bounds(row, col):
            # Out of bounds positions can't be empty, since they are invalid
            # But we want to maintain determinism in this method
            # So, assume inbounds check was done before
            raise IndexError(f"Cell ({row}, {col}) is not in bounds for a {self.size}x{self.size} board")
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if every cell contains a Player, False otherwise.
        """
        return all(all(cell is not None for cell in row) for row in self.grid)

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the internal grid representation for inspection.

        Returns:
            A new list-of-lists representing the board, where None indicates empty cells.
        """
        return [row[:] for row in self.grid]