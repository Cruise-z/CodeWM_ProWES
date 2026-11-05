"""Board representation and operations for the Caro game.

This module provides the Board class, which manages the game grid,
provides methods for accessing and modifying individual cells,
and handles boundary checks and board status detection.
"""

from typing import List, Optional, final

from .types import Player


@final
class Board:
    """Represents the game board for the Caro game.

    The board is a square grid of a specified size, typically 15x15,
    with cells that can be empty or occupied by a Player.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new Board instance.

        Args:
            size: The dimension of the square board. Must be >= 1.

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
        """Check if a position is within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the coordinates are valid, False otherwise.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at a specific board location.

        Assumes the coordinates are valid (within bounds).

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player at that cell, or None if empty.
        """
        return self._grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a specific board location is empty.

        Assumes the coordinates are valid (within bounds).

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is None, False otherwise.
        """
        return self._grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a specific board location to a player.

        Assumes the coordinates and player are valid (within bounds
        and not None).

        Args:
            row: The row index of the cell to set.
            col: The column index of the cell to set.
            player: The player to place at this cell.
        """
        self._grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board has no empty spaces.

        Returns:
            True if all cells are filled, False otherwise.
        """
        for row in self._grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Return a deep copy of the internal board representation.

        Useful for inspection or external observation.

        Returns:
            A nested list representing the current board state.
        """
        return [row[:] for row in self._grid]