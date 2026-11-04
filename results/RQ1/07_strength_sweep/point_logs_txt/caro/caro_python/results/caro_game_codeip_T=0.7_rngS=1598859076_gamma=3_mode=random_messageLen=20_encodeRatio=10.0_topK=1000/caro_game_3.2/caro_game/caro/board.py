"""Board representation and operations for the Caro game."""

from typing import List, Final
from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of a fixed size (default 15x15).
    Each cell can either be empty (None) or contain a player's stone.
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
        self._size: Final[int] = size
        # Initialize a grid of None values representing empty cells
        self._grid: List[List[Player | None]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the coordinates are valid, False otherwise.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def get_cell(self, row: int, col: int) -> Player | None:
        """Get the contents of a specific cell.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player who owns the cell or None if the cell is empty.
        """
        return self._grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a specific cell is empty.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty, False otherwise.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the contents of a specific cell to a player.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player whose stone will be placed in the cell.
        """
        self._grid[row][col] = player

    def is_full(self) -> bool:
        """Check whether all cells on the board are filled.

        Returns:
            True if the board is full, False otherwise.
        """
        return all(
            self.get_cell(row, col) is not None
            for row in range(self._size)
            for col in range(self._size)
        )

    def to_matrix(self) -> List[List[Player | None]]:
        """Return a copy of the board's internal state as a 2D list.

        Returns:
            A new list of lists mirroring the board's state.
        """
        # Create a deep copy to avoid mutation from outside
        return [row[:] for row in self._grid]