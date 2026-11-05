"""Board representation and operations for the Caro game."""

from typing import List, Optional, cast

from .types import Player


class Board:
    """Represents the game board as a square grid."""

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The size of the square board (default is 15).
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size: int = size
        # Initialize grid with None values
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given position is within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the position is valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying the specified cell.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The Player who occupies the cell or None if empty.

        Raises:
            IndexError: If the position is out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell position out of bounds")

        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty, False otherwise.

        Raises:
            IndexError: If the position is out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell position out of bounds")

        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified cell to the given player.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player to place on the cell.

        Raises:
            IndexError: If the position is out of bounds.
            ValueError: If the cell is already occupied.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell position out of bounds")

        if not self.is_empty(row, col):
            raise ValueError("Cannot set a cell that is already occupied")

        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Return a deep copy of the board's grid as a matrix.

        Returns:
            A new 2D list representing the current state of the board.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]