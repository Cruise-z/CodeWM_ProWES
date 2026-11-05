"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of a specified size (default is 15x15),
    initialized with empty cells represented by None.
    """

    def __init__(self, size: int = 15) -> None:
        """Initializes the board with a specified size.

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
        """Checks if the given position (row, col) is within board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the position is within the board's dimensions,
            False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieves the player at a specific board location.

        Assumes the given position is within bounds.
        For safety, callers should always check in_bounds() first.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player at that position (Player.X or Player.O), or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Checks if a specific board cell is empty.

        Assumes the given position is within bounds.
        For safety, callers should always check in_bounds() first.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell contains None,
            False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Places a stone (player) onto the board at a specific location.

        Assumes the given position is within bounds and that the cell is currently empty.
        For safety, callers should validate these preconditions before invoking.

        Args:
            row: The row index where the stone is to be placed.
            col: The column index where the stone is to be placed.
            player: The player placing the stone (Player.X or Player.O).
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Checks if the entire board is filled with stones.

        Returns:
            True if all cells are occupied (no None values),
            False otherwise.
        """
        return all(
            all(cell is not None for cell in row) for row in self.grid
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Returns a deep copy of the internal board representation as a matrix.

        The returned matrix is independent from the internal state.
        Modifications to the matrix should not affect the internal board structure.

        Returns:
            A nested list representing the current board state.
        """
        return [row[:] for row in self.grid]