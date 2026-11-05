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

        Precondition:
            The cell coordinates (row, col) must be valid (checked by callers).
        """
        return self._grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the cell is empty (contains None), False otherwise.

        Precondition:
            The cell coordinates (row, col) must be valid (checked by callers).
        """
        return self._grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified cell to be occupied by the given player.

        Args:
            row: The row index.
            col: The column index.
            player: The player who will occupy the cell.

        Precondition:
            The cell coordinates (row, col) must be valid and empty (checked by callers).
        """
        self._grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with players.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        for row in range(self._size):
            for col in range(self._size):
                if self._grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the board as a 2D list.

        Returns:
            A new 2D list representing the board state.
        """
        return [row[:] for row in self._grid]