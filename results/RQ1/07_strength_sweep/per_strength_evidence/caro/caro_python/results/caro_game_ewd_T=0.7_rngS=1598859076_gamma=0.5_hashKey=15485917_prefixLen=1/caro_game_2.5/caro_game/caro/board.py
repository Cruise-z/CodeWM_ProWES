"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of a specified size (default 15x15),
    where each cell can be empty (None) or occupied by a player ('X' or 'O').
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The size of the square board (default is 15).

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1.")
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
        """Get the player occupying the specified cell.

        Precondition: The caller must ensure that (row, col) are valid coordinates.
                      Violation may lead to unexpected results or exceptions.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player ('X' or 'O') occupying the cell, or None if empty.

        Raises:
            IndexError: If the coordinates are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell coordinates are out of bounds.")
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Precondition: The caller must ensure that (row, col) are valid coordinates.
                      Violation may lead to unexpected results or exceptions.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty (contains None), False otherwise.

        Raises:
            IndexError: If the coordinates are out of bounds.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified cell to be occupied by the given player.

        Precondition: The caller must ensure that (row, col) are valid and the cell is empty.
                      Violation may lead to unexpected results or exceptions.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player ('X' or 'O') who owns this cell.

        Raises:
            IndexError: If the coordinates are out of bounds.
            ValueError: If the cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell coordinates are out of bounds.")
        if not self.is_empty(row, col):
            raise ValueError("Cannot place a stone on an occupied cell.")
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board has no empty cells left.

        Returns:
            True if all cells are filled with players, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the internal grid representation.

        Returns:
            A new nested list representing the current board state.
        """
        return [row[:] for row in self.grid]