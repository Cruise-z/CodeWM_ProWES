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
            size: The dimension of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size: int = size
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a position (row, col) is within board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the position is within bounds, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at a specific cell (row, col).

        Assumes the cell is within bounds. Callers should guarantee this.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player at that cell, or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a specific cell (row, col) is empty.

        Assumes the cell is within bounds. Callers should guarantee this.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is None, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a specific cell (row, col) to a player.

        Assumes the cell is within bounds and currently empty.
        Callers should validate these conditions before calling.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player to place at that cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with players.

        Returns:
            True if all cells are filled, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Return a deep copy of the internal board representation.

        Useful for observers or external inspection of the current board state.

        Returns:
            A deep copy of the grid as a list of lists of Players or None.
        """
        return [row[:] for row in self.grid]