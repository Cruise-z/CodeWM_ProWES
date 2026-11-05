"""Board representation and operations for the Caro game."""
from typing import List, Final

from .types import Player


class Board:
    """A 15x15 grid representing the Caro game board."""

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with given size.

        Args:
            size: The dimension of the square board. Must be >= 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size: Final[int] = size
        self.grid: List[List[Player | None]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the position (row, col) is valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Player | None:
        """Get the player occupying a cell if any.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player who owns this cell or None if the cell is unoccupied.

        Precondition: Cell must be within board bounds as checked by in_bounds.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check whether a cell is unoccupied.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is unoccupied, False otherwise.

        Precondition: Cell must be within board bounds as checked by in_bounds.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a cell's occupant.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player to assign to the cell.

        Precondition: Cell must be within board bounds and empty as checked by in_bounds and is_empty,
                      otherwise this operation will raise an IndexError.

        Postcondition: Cell contains player value.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check whether every board cell is occupied.

        Returns:
            True if all cells are filled, False otherwise.
        """
        for row in self.grid:
            if any(cell is None for cell in row):
                return False
        return True

    def to_matrix(self) -> List[List[Player | None]]:
        """Return a copy of internal state represented as a 2D list.

        Returns:
            Deep copy of board represented as list of lists
        """
        return [row[:] for row in self.grid]