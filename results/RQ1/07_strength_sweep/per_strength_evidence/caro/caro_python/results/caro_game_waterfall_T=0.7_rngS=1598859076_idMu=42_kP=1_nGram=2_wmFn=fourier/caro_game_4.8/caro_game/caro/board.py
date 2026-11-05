"""Board representation and operations for the Caro game."""

from typing import List, Optional, final

from .types import Player


@final
class Board:
    """Represents the game board for Caro.

    The board is a square grid of configurable size (default 15x15),
    where each cell can contain a Player (X or O) or be empty (None).
    """

    __slots__ = ("_size", "_grid")

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The number of rows/columns of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")

        self._size: int = size
        # Initialize grid with all None values
        self._grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both row and col are valid indices for the board, False otherwise.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying the specified cell.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player occupying the cell, or None if the cell is empty.
        """
        return self._grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the specified cell is empty, False otherwise.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified cell to be occupied by the given player.

        Args:
            row: The row index of the cell to set.
            col: The column index of the cell to set.
            player: The player to place on the cell.

        Raises:
            AssertionError: if the specified cell is out of bounds or not empty.
        """
        assert self.in_bounds(row, col), f"Coordinates ({row}, {col}) are out of bounds"
        assert self.is_empty(row, col), f"Cell ({row}, {col}) is not empty"
        self._grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board has no empty cells left.

        Returns:
            True if the board is completely filled, False otherwise.
        """
        for row in self._grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Get a copy of the internal board representation.

        Returns:
            A new list of lists representing the current board state,
            ensuring internal state is protected against external mutation.
        """
        return [row[:] for row in self._grid]