"""Board representation and operations for the Caro game."""

from typing import List, Optional, final

from .types import Player


@final
class Board:
    """Represents the game board for Caro.

    The board is a square grid of a specified size, initialized with empty cells.
    Each cell can either be empty (None) or occupied by a Player (X or O).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a square board of the given size.

        Args:
            size: The dimension of the square board. Must be at least 1.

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
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both row and col are within valid range [0, size), False otherwise.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at the specified position.

        Assumes the coordinates are valid (within bounds).
        This method does not validate bounds.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            The player at the given position, or None if empty.
        """
        return self._grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Assumes the coordinates are valid (within bounds).
        This method does not validate bounds.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the cell is empty (None), False otherwise.
        """
        return self._grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified cell to the given player.

        Assumes the coordinates are valid (within bounds) and the cell is empty.
        This method does not validate bounds or emptiness.

        Args:
            row: The row index.
            col: The column index.
            player: The player to place at this location.
        """
        self._grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if no cells are empty, False otherwise.
        """
        for row in self._grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the internal grid representation.

        Returns:
            A new 2D list representing the current board state.
        """
        return [row[:] for row in self._grid]