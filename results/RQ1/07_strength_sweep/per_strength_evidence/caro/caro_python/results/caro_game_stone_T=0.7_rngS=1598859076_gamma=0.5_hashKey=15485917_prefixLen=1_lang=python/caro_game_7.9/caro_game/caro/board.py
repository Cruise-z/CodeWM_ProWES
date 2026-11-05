"""Board representation and operations for the Caro game.

This module provides the Board class which manages the state of the game
board, including checking bounds,cell occupancy, and detecting when the
board is full.
"""

from typing import List, Optional
from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of a specified size (default 15x15) where
    each cell can contain either a Player (X or O) or be empty (None).

    Attributes:
        size: The dimension of the square board.
        grid: A 2D list representing the current board state.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new Board with the given size.

        Args:
            size: The dimension of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size = size
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a position (row, col) is within board boundaries.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if row and col are valid indices for the board, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at a specific location on the board.

        Assumes the coordinates are valid (within board boundaries).
        For use by modules with appropriate boundary checks.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            The player at that position, or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a specific location on the board is empty.

        Assumes the coordinates are valid (within board boundaries).
        For use by modules with appropriate boundary checks.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if cell is None, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a specific location on the board to a player.

        Assumes the coordinates and player are valid.
        For use by modules with appropriate boundary and emptiness validation.

        Args:
            row: The row index.
            col: The column index.
            player: The player (Player.X or Player.O) to place.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board has no empty spaces.

        Returns:
            True if all cells are filled, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the internal board representation.

        Useful for observers or external modules to safely view state
        without modifying the internal board.

        Returns:
            A deep copy of the internal board's grid.
        """
        return [row[:] for row in self.grid]