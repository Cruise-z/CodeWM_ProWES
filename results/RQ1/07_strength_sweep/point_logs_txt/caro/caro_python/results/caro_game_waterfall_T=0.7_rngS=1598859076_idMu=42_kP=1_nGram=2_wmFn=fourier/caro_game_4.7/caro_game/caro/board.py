"""Board representation and operations for the Caro game."""

from typing import List, Optional, final

from .types import Player


@final
class Board:
    """Represents the game board for Caro.

    The board is a square grid of a given size (default 15x15) where each cell
    can contain a player's stone ('X' or 'O') or be empty (None).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the Board with a given size.

        Args:
            size: The dimension of the square board (default 15).

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self._size: int = size
        self._grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    @property
    def size(self) -> int:
        """Get the size of the board."""
        return self._size

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given position is within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the position is valid, False otherwise.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the content of a cell at the specified position.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player occupying the cell, or None if the cell is empty.
            Precondition: The given position must be in bounds.

        Raises:
            AssertionError: If the position is out of bounds.
        """
        assert self.in_bounds(row, col), "Position must be in bounds"

        return self._grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty, False otherwise.
            Precondition: The given position must be in bounds.

        Raises:
            AssertionError: If the position is out of bounds.
        """
        assert self.in_bounds(row, col), "Position must be in bounds"

        return self._grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player's stone in the specified cell.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player ('X' or 'O') whose stone is to be placed.

        Precondition: The given position must be in bounds and the cell must be empty.
        Postcondition: The specified cell contains the given player's stone.

        Raises:
            AssertionError: If the position is out of bounds or cell is not empty.
        """
        assert self.in_bounds(row, col), "Position must be in bounds"
        assert self.is_empty(row, col), "Cell must be empty"

        self._grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board has no empty cells left.

        Returns:
            True if the board is full, False otherwise.
        """
        for row in self._grid:
            for cell in row:
                if cell is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the board's current state as a 2D list.

        Returns:
            A new 2D list representing the current board state.
        """
        return [row[:] for row in self._grid]