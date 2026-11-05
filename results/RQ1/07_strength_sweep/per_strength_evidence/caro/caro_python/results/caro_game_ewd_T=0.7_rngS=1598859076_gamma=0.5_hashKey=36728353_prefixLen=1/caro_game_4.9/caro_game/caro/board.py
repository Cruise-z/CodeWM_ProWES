"""Board representation and operations for the Caro game."""

from typing import List, Optional, final

from .types import Player


@final
class Board:
    """Represents the game board with a grid of cells.

    The board is initialized as a size x size matrix with all cells empty (None).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a board of given size.

        Args:
            size: The width and height of the square board (default is 15).
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self._size: int = size
        self._grid: List[List[Optional[Player]]] = [[None] * size for _ in range(size)]

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player who owns a cell.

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
        return self._grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player who owns a cell.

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
            raise ValueError(f"Cell ({row}, {col}) is already occupied")
        self._grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a given position is within the board.

        Args:
            row: The row coordinate.
            col: The column coordinate.

        Returns:
            True if the position is valid, false otherwise.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a given cell is empty.

        Args:
            row: The row coordinate.
            col: The column coordinate.

        Returns:
            True if the cell is empty, false otherwise.
        """
        return self.get_cell(row, col) is None

    def is_full(self) -> bool:
        """Check if the board contains no empty cells.

        Returns:
            True if the board is completely filled with players' stones,
            false otherwise.
        """
        return all(cell is not None for row in self._grid for cell in row)

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board grid representation.

        Returns:
            A new list of lists containing the current state of the board.
        """
        return [row[:] for row in self._grid]

    @property
    def size(self) -> int:
        """Get the size of the board."""
        return self._size