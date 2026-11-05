"""Board representation and operations for the Caro game.

This module provides the Board class which manages the game grid,
provides methods for accessing and updating board cells, and
implements basic board validation checks.
"""

from typing import List, Optional
from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of a specified size (default is 15x15),
    with cells that can contain either a Player's stone or remain empty.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new Board instance.

        Args:
            size: The dimension of the square board (size x size). Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size: int = size
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if coordinates are within board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if coordinates are valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at a specific location on the board.

        Assumes the coordinates are valid (within board boundaries).
        For boundary checks see in_bounds() method.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            The Player at that position if occupied, otherwise None.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a specific location on the board is empty.

        Assumes the coordinates are valid (within board boundaries).
        For boundary checks see in_bounds() method.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if cell is empty (None), False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a specific location on the board to a player's stone.

        Assumes the coordinates and player are valid, and that the cell
        is currently empty. These checks should be performed by the caller
        (e.g. Game class).

        Args:
            row: The row index.
            col: The column index.
            player: The player placing their stone at this cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board has no empty cells left.

        Returns:
            True if all cells are filled, False otherwise.
        """
        for row in self.grid:
            if any(cell is None for cell in row):
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the internal board representation.

        Useful for reading board state externally without direct access
        to the internal data structure.

        Returns:
            A nested list representing the current board state.
        """
        return [row[:] for row in self.grid]