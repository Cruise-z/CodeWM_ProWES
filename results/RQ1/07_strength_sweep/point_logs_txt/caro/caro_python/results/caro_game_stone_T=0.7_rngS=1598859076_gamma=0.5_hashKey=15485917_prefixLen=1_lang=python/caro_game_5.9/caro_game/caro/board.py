"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for the Caro game."""

    def __init__(self, size: int = 15) -> None:
        """Initialize a square board of the given size.

        Args:
            size: The dimension of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size = size
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a position is within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the position is within bounds, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at a specific position on the board.

        Assumes the position is within bounds. Callers should ensure
        in_bounds() is true before calling this method.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            The player at the specified position, or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a position on the board is empty.

        Assumes the position is within bounds. Callers should ensure
        in_bounds() is true before calling this method.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the cell is empty, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a position on the board to a specific player.

        Assumes the position is within bounds and empty. Callers should
        ensure in_bounds() and is_empty() return True before calling this
        method.

        Args:
            row: The row index.
            col: The column index.
            player: The player to set the cell to.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with stones.

        Returns:
            True if all cells are filled, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Return a deep copy of the board's grid.

        Returns:
            A new 2D list representing the current board state.
        """
        return [row[:] for row in self.grid]