"""Board representation and operations for the Caro game."""

from typing import List, Final
from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of size x size, initially filled with None values.
    Players can place their stones (X or O) on empty cells.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the specified size.

        Args:
            size: The dimension of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size: Final[int] = size
        # Create a 2D list initialized with None values
        self.grid: List[List[Player | None]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if (row, col) is within the board dimensions, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Player | None:
        """Get the value of the cell at the specified coordinates.

        Requires that the coordinates are within the board boundaries.
        Call in_bounds() first to verify.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            The player occupying the cell, or None if it's empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the cell at the specified coordinates is empty.

        Requires that the coordinates are within the board boundaries.
        Call in_bounds() first to verify.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            True if the cell is None, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player's stone at the specified coordinates.

        Requires that the coordinates are within the board boundaries and
        the cell is currently empty.

        Args:
            row: Row index to set.
            col: Column index to set.
            player: The player placing the stone.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if there are no empty cells, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Player | None]]:
        """Return a deep copy of the internal grid representation.

        Returns:
            A new 2D list representing the board state.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]