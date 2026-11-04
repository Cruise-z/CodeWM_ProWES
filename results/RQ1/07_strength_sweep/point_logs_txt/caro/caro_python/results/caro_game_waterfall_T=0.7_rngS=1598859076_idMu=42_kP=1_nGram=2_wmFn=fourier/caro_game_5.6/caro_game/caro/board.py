"""Board representation and operations for Caro game."""

from typing import List, final

from .types import Player


@final
class Board:
    """Represents the game board for Caro.

    The board is a square grid of given size, initialized with empty cells.
    Each cell can contain a Player (X or O) or be empty (None).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the Board with a given size.

        Args:
            size: The dimension of the square board. Defaults to 15.
                  Must be greater than or equal to 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self._size: int = size
        self._grid: List[List[Player | None]] = [[None] * size for _ in range(size)]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given position is within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the position is within the board's dimensions,
            False otherwise.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def get_cell(self, row: int, col: int) -> Player | None:
        """Get the content of a cell at the specified position.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player occupying the cell (Player.X or Player.O) or None if empty.
            Precondition: The row and col are valid indices (checked by caller).
        """
        return self._grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the specified cell is empty, False otherwise.
            Precondition: The row and col are valid indices (checked by caller).
        """
        return self._grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a cell to a player's marker.

        Args:
            row: The row index of the cell to set.
            col: The column index of the cell to set.
            player: The player to set the cell to.

        Raises:
            AssertionError: If the specified cell is out of bounds
                            or not currently empty.
        """
        assert self.in_bounds(row, col), f"Position ({row}, {col}) is out of bounds"
        assert self.is_empty(row, col), f"Position ({row}, {col}) is not empty"
        self._grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board has no empty cells left.

        Returns:
            True if the board is full, False otherwise.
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