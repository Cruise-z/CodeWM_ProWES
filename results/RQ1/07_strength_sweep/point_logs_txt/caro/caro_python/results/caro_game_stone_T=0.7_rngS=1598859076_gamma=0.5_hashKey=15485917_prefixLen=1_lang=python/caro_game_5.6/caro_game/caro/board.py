"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for the Caro game.

    The board is a square grid of a specified size, defaulting to 15x15.
    Each cell can contain either a Player (X or O) or None, indicating
    an empty cell.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new Board with the given size.

        Args:
            size: The number of rows and columns in the square board.
                Must be at least 1.

        Raises:
            ValueError: If the size is less than 1.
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
            True if both row and col are within valid range [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at the specified position on the board.

        Assumes the coordinates are valid (within board boundaries).
        The caller must ensure the coordinates are in bounds.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player at that position, or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a specific cell on the board is empty.

        Assumes the coordinates are valid (within board boundaries).
        The caller must ensure the coordinates are in bounds.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is None, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a specific cell on the board to the given player.

        Assumes the coordinates are valid (within board boundaries)
        and that the cell is currently empty.
        The caller is responsible for validating these preconditions.

        Args:
            row: The row index of the cell to set.
            col: The column index of the cell to set.
            player: The player (X or O) to place on the cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with stones.

        Returns:
            True if all cells are filled (no None values), False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Return a deep copy of the internal board representation.

        Useful for inspecting or visualizing the current board state
        without modifying the internal state.

        Returns:
            A nested list representing the current board layout.
        """
        return [row[:] for row in self.grid]