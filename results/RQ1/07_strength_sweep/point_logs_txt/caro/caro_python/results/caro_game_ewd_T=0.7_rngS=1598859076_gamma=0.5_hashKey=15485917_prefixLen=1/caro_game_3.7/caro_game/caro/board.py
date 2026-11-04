"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of a specified size (default 15x15) where
    each cell can contain a player's stone (X or O) or be empty (None).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The size of the square board (must be at least 1).

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size = size
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both row and col are within valid range [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at the specified position.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            The player at that position (Player.X, Player.O) or None if empty.

        Note:
            This method does not validate bounds - callers must ensure
            that (row, col) are valid before calling.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified position is empty.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the cell at (row, col) is None, False otherwise.

        Note:
            This method does not validate bounds - callers must ensure
            that (row, col) are valid before calling.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified position to the given player.

        Args:
            row: The row index.
            col: The column index.
            player: The player to place at this position.

        Note:
            This method does not validate bounds or emptiness - callers must ensure
            that (row, col) are valid and empty before calling.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with stones.

        Returns:
            True if no cells are empty (None), False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the internal board representation.

        Returns:
            A new list of lists representing the current board state.
        """
        return [row[:] for row in self.grid]