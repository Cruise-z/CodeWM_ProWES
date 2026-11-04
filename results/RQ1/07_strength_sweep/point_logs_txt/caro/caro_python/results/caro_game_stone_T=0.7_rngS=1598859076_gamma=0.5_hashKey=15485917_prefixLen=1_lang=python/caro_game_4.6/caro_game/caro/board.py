"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for the Caro game.

    The board is a square grid of a specified size, initialized with empty cells.
    Each cell can contain either a Player (X or O) or None if empty.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new board with the given size.

        Args:
            size: The dimension of the square board (default is 15).

        Raises:
            ValueError: If the size is less than 1.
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
        """Get the player at the specified position on the board.

        Assumes the coordinates are valid (within bounds).

        Args:
            row: The row index.
            col: The column index.

        Returns:
            The player at the cell (row, col) or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified position on the board is empty.

        Assumes the coordinates are valid (within bounds).

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the cell is empty (None), False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified position on the board to the given player.

        Assumes the coordinates are valid (within bounds) and the cell is empty.

        Args:
            row: The row index.
            col: The column index.
            player: The player to place at this cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are filled.

        Returns:
            True if no cells are empty, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Return a deep copy of the internal board representation.

        This provides a read-only view of the current board state.

        Returns:
            A list of lists representing the current board state.
        """
        return [row[:] for row in self.grid]