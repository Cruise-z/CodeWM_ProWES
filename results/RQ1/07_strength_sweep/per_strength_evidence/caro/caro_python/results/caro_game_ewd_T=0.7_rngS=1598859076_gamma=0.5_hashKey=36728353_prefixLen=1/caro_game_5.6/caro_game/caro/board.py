"""Board representation and operations for the Caro game.

This module implements the Board class which manages the game grid,
providing methods to query and update cell states, check bounds,
detect full boards, and retrieve the board matrix for observation.
"""

from typing import List, Optional, final

from .types import Player


@final
class Board:
    """Represents the game board with a grid of cells.

    The board uses a two-dimensional list of Player values or None,
    where None indicates an empty cell. The grid dimensions are fixed
    at initialization time and cannot change during gameplay.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new board with the specified size.

        Args:
            size: The width and height of the square board (default is 15).

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self._size: final[int] = size
        # Initialize an empty board with None values
        self._grid: final[List[List[Optional[Player]]]] = [
            [None] * size for _ in range(size)
        ]

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player who occupies a given cell.

        Args:
            row: Row index (0-based).
            col: Column index (0-based).

        Returns:
            The Player occupying the cell or None if the cell is empty.

        Raises:
            IndexError: If the row/column indices are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell ({row}, {col}) is out of bounds for a {self._size}x{self._size} board")
        return self._grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player who occupies a given cell.

        This method does no validity checking beyond bounds.

        Args:
            row: Row index (0-based).
            col: Column index (0-based).
            player: Player to place on this cell.

        Raises:
            IndexError: If the row/column indices are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell ({row}, {col}) is out of bounds for a {self._size}x{self._size} board")
        self._grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a given row/column pair refers to an valid board cell.

        Args:
            row: Row index (0-based).
            col: Column index (0-based).

        Returns:
            True if the row/column indices are within acceptable boundaries.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a given cell is unoccupied (has no player).

        Args:
            row: Row index (0-based).
            col: Column index (0-based).

        Returns:
            True if the specified cell contains none.

        Raises:
            IndexError: If the row/column indices are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell ({row}, {col}) is out of bounds for a {self._size}x{self._size} board")
        return self._grid[row][col] is None

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        This is computed by scanning the entire matrix for any None values.

        Returns:
            True if every cell contains a Player, false otherwise.
        """
        return all(cell is not None for row in self._grid for cell in row)

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the internal grid representation.

        This allows external consumers (like UIs or observers) to access
        current board content without modifying internal state directly.

        Returns:
            A new list of lists containing player values or None.
        """
        return [row[:] for row in self._grid]

    @property
    def size(self) -> int:
        """Retrieve the size dimension of the board.

        Returns:
            Number of rows/columns of the square board.
        """
        return self._size