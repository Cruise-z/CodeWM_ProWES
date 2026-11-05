"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for the Caro game.

    The board is a square grid of a specified size (default is 15x15),
    initialized with empty cells represented as None.
    """

    def __init__(self, size: int = 15) -> None:
        """Initializes the board with the specified size.

        Args:
            size: The dimension of the square board (size x size). Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size = size
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Checks if the given position is within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the position is within bounds, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Gets the player at a specific cell location.

        Assumes the cell is within bounds - callers must ensure this.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player at that cell (Player.X or Player.O), or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Checks if a specific cell is empty.

        Assumes the cell is within bounds - callers must ensure this.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty (contains None), False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Sets a specific cell to a player.

        Assumes the cell is within bounds and currently empty - callers must ensure these conditions.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player to place at that cell (Player.X or Player.O).
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Checks if all cells on the board are filled.

        Returns:
            True if no cells are empty (None), False otherwise.
        """
        for row in self.grid:
            if any(cell is None for cell in row):
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Returns a deep copy of the internal board representation.

        Useful for observers that need a read-only view of the current board state.

        Returns:
            A nested list representing the current board state.
        """
        return [row[:] for row in self.grid]