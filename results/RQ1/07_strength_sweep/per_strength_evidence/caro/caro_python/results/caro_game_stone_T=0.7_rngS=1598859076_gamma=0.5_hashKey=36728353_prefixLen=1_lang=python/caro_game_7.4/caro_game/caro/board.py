"""Board representation and operations for the Caro game.

This module implements the board logic for the Caro game, providing
methods to manage the grid, check bounds, and determine game state.
"""

from typing import List, Optional, cast

from .types import Player


class Board:
    """Represents the game board for Caro.

    A board is a square grid (default 15x15) that stores player information
    and provides methods for board operations.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a board with the specified size.

        Args:
            size: The size of the square board (default 15).
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size = size
        # Initialize an empty board with None values
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given row and column indices are within the board.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both indices are within valid bounds, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player in the specified cell.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player who owns the cell, or None if the cell is empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the specified cell is None, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player in the specified cell.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player who owns the cell.

        Raises:
            IndexError: If the row or col is not in bounds.
            ValueError: If the specified cell is already occupied.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates are out of the board")
        if not self.is_empty(row, col):
            raise ValueError("Cannot set cell: it is already occupied")
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with players.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board grid.

        This returns a matrix representation where None represents an unoccupied
        cell, and either Player.X or Player.O denote an occupied cell.

        Returns:
            A new two dimensional list with the board content.
        """
        return [row[:] for row in self.grid]