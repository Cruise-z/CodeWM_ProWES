"""Board representation and operations for Caro game."""

from typing import List, final

from .types import Player


@final
class Board:
    """Represents the game board for Caro.

    The board is a square grid of given size, initialized with empty cells.
    Each cell can contain either None (empty), Player.X, or Player.O.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")

        self._size: int = size
        self._grid: List[List[Player | None]] = [[None] * size for _ in range(size)]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given row and column indices are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the position is within the bounds of the board, False otherwise.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def get_cell(self, row: int, col: int) -> Player | None:
        """Get the content of the specified cell.

        Args:
            row: The row index of the cell to get.
            col: The column index of the cell to get.

        Returns:
            The player occupying the cell (Player.X or Player.O) or None if the cell is empty.
        """
        return self._grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Args:
            row: The row index of the cell to check.
            col: The column index of the cell to check.

        Returns:
            True if the specified cell is empty, False otherwise.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified cell to the given player.

        Args:
            row: The row index of the cell to set.
            col: The column index of the cell to set.
            player: The player to set the cell to.

        Raises:
            AssertionError: if the position is out of bounds or not empty.
        """
        assert self.in_bounds(row, col), f"Position ({row},{col}) is out of bounds"
        assert self.is_empty(row, col), f"Position ({row},{col}) is occupied"

        self._grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with players.

        Returns:
            True if the board contains no empty cells, False otherwise.
        """
        for row in self._grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Player | None]]:
        """Get a copy of the internal board representation.

        Returns:
            A new two-dimensional list representing the current state of the board.
        """
        return [row[:] for row in self._grid]