"""Board representation and operations for the Caro game.

This module implements the Board class which manages the game grid,
providing methods for cell access, bounds checking, and board state
detection including full-board checks.
"""

from typing import List, Optional, cast

from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of size x size, initialized with None
    values to indicate empty cells. Cells can be set to either Player.X
    or Player.O to indicate occupied positions.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new square board of the specified size.

        Args:
            size: The width and height of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size = size
        # Initialize board with None values
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player occupying a given cell.

        Args:
            row: Row index (0-based).
            col: Column index (0-based).

        Returns:
            The player who owns the cell or None if unoccupied.
        """
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player in a given cell.

        Args:
            row: Row index (0-based and within bounds).
            col: Column index (0-based and within bounds).
            player: Player to set in this cell.
        """
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the provided indices are within valid board dimensions.

        Args:
            row: Row index (0-based).
            col: Column index (0-based).

        Returns:
            True if both indices are within [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Determine whether a given cell is empty.

        Args:
            row: Row index (0-based and within bounds).
            col: Column index (0-based and within bounds).

        Returns:
            True if the specified cell contains None, False otherwise.
        """
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Iterates through every row and column checking for any None values.

        Returns:
            True if all cells are populated, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Provide a deep copy view of the board grid.

        This is typically used for inspection or external representation
        without modifying internal state.

        Returns:
            A new list of lists mirroring the internal grid representation.
        """
        return [row[:] for row in self.grid]