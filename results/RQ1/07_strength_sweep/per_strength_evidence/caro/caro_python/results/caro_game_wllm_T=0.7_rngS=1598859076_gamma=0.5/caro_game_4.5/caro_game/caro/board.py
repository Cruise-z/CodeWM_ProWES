"""Board representation and operations for the Caro game."""

from typing import List, Optional, final

from .types import Player


@final
class Board:
    """Represents the game board for Caro.

    The board is a square grid of a fixed size (default 15x15) where each cell
    can be occupied by a Player ('X' or 'O'), or empty (None).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board (size x size). Must be >= 1.

        Raises:
            ValueError: If the size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self._size: int = size
        self._grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the coordinates are valid (i.e. 0 <= row < size and 0 <= col < size),
            False otherwise.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying the specified cell.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            The Player occupying the cell, or None if the cell is empty.

        Note:
            The caller is responsible for ensuring that the coordinates are valid
            by checking in_bounds() first.
        """
        return self._grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the cell at (row, col) is None, False otherwise.

        Note:
            The caller is responsible for ensuring that the coordinates are valid
            by checking in_bounds() first.
        """
        return self._grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified cell to be occupied by the given player.

        Args:
            row: The row index.
            col: The column index.
            player: The Player to place on the board.

        Note:
            The caller is responsible for ensuring that the coordinates are valid
            and that the cell is currently empty (checked via in_bounds() and is_empty()).
        """
        self._grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with players' stones.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        for row in range(self._size):
            for col in range(self._size):
                if self._grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board's internal grid.

        Returns:
            A new 2D list representing the current board state.
        """
        # Create a deep copy of the grid to prevent external modification of the board state
        return [row.copy() for row in self._grid]