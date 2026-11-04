"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of a specified size, initialized with empty cells.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a square board of the given size.

        Args:
            size: The dimension of the square board. Must be at least 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size = size
        self.grid: List[List[Optional[Player]]] = [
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
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at the specified position.

        Assumes the coordinates are valid (within bounds).

        Args:
            row: The row index.
            col: The column index.

        Returns:
            The player at the specified position, or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified position is empty.

        Assumes the coordinates are valid (within bounds).

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the cell is empty, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified position to the given player.

        Assumes the coordinates are valid (within bounds) and the cell is empty.

        Args:
            row: The row index.
            col: The column index.
            player: The player to set in the cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board has no empty cells left.

        Returns:
            True if all cells are filled, False otherwise.
        """
        return all(all(cell is not None for cell in row) for row in self.grid)

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Return a deep copy of the internal board representation.

        Returns:
            A new 2D list representing the current board state.
        """
        return [row[:] for row in self.grid]