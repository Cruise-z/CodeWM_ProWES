"""Board representation and operations for the Caro game.

This module provides the Board class, which represents the game board
and contains all operations for managing stone placements and checking
board states.
"""

from typing import List, Optional
from caro.types import Player


class Board:
    """Represents the_game board for the Caro game.

    The board is a rectangular grid (size x size) where each cell can contain
    a stone belonging to a specific player or remain unoccupied (None).

    The board is 0-indexed, with rows and columns ranging from 0 to size-1.
    """

    def __init__(self, size: int = 15) -> None:
        """
        Initialize an empty game board.

        Args:
            size: The dimension of the square board (size x size). Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")

        self._size = size
        self._grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if coordinates (row, col) are valid for this board.

        Valid coordinates satisfy 0 <= row < size and 0 <= col < size.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if coordinates are valid, False otherwise.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """
        Get the player at a specific location on the board.

        Assumes that (row, col) are valid board locations.
        The caller is expected to ensure coordinates passed here
        are valid (e.g. via in_bounds).

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player at that position or None if empty.
        """
        return self._grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """
        Determine if a specific location on the board is currently empty.

        Assumes that (row, col) are valid board locations.
        The caller is expected to ensure coordinates passed here
        are valid (e.g. via in_bounds).

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if cell is None, False otherwise.
        """
        return self._grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """
        Place a stone of the specified player at a location on the board.

        Assumes that (row, col) are valid board locations and that the cell
        at that location is currently empty.
        The caller is expected to ensure these preconditions are met.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player placing the stone.
        """
        self._grid[row][col] = player

    def is_full(self) -> bool:
        """
        Determine if the board has no remaining free spaces.

        Iterates over all cells to count occupied positions.

        Returns:
            True if ALL cells are filled (occupied by players),
            False otherwise.
        """
        for row in range(self._size):
            for col in range(self._size):
                if self._grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """
        Create a deep copy of the internal board representation.

        Provides read access to the current board's state.

        Returns:
            Deep copy of the internal board (list[list[Optional[Player]]]).
        """
        return [row[:] for row in self._grid]