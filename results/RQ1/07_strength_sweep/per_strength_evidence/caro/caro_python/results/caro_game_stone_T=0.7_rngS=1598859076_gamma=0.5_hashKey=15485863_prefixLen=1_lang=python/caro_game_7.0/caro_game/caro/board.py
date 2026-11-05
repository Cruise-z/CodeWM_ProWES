"""Board representation and operations for the Caro game.

This module provides the Board class which encapsulates the game board state
and provides necessary operations for checking cell occupancy, boundaries,
and board fullness.
"""

from typing import List, Final
from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of configurable size (default 15x15).
    Cells can hold.Player instances or None to indicate empty slots.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a square grid of given size.

        Args:
            size: Positive integer indicating the dimension of the square board.
                  Defaults to 15.

        Raises:
            ValueError: If the size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1.")
        
        self.size: Final[int] = size
        # Create an empty grid filled with None values
        self.grid: List[List[Player | None]] = [[None for _ in range(size)] for _ in range(size)]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a cell position is within the board boundaries.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if (row, col) is within the bounds [0, size) x [0, size).
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Player | None:
        """Retrieve the occupant of a cell at the specified coordinates.

        Requires that coordinates are valid (checked via in_bounds).

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            The player occupying the cell, or None if it's empty.

        Note:
            The caller must guarantee that (row, col) are valid coordinates.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell at the specified coordinates is currently unoccupied.

        Requires that coordinates are valid (checked via in_bounds).

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            True if cell is None (unoccupied), False otherwise.

        Note:
            The caller must guarantee that (row, col) are valid coordinates.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player token at the specified coordinates.

        Requires that coordinates are valid and that the cell is currently empty.

        Args:
            row: Row index to set.
            col: Column index to set.
            player: Player instance representing X or O token to place.

        Note:
            The caller must guarantee that (row, col) are valid and unoccupied.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Determine whether all cells in the board are occupied.

        Returns:
            True if every cell contains a player token, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.is_empty(row, col):
                    return False
        return True

    def to_matrix(self) -> List[List[Player | None]]:
        """Create a deep copy of the internal game board representation.

        Returns:
            A new 2-D list representing a snapshot of the board state.
        """
        # Create new list structure to prevent accidental modification from caller
        return [row[:] for row in self.grid]