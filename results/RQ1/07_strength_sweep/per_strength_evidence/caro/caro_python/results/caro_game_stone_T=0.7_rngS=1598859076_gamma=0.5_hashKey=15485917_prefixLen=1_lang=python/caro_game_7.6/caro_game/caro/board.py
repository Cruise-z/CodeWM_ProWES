"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for the Caro game.

    The board is a square grid of a specified size, typically 15x15.
    Each cell can contain either a Player (X or O) or be empty (None).
    """

    def __init__(self, size: int = 15) -> None:
        """Initializes the board with empty cells.

        Args:
            size: The dimension of the square board. Must be at least 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size = size
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Checks if the given row and column coordinates are within board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if coordinates are valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Gets the player at a specific location on the board.

        Assumes the coordinates provided are valid (within board bounds).
        Clients must ensure coordinates are in-bound prior to calling this.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            The player at that position, or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Checks if a specific location on the board is empty.

        Assumes the coordinates provided are valid (within board bounds).
        Clients must ensure coordinates are in-bound prior to calling this.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if cell is empty, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Sets a specific location on the board to a player.

        Assumes the coordinates provided are valid (within board bounds)
        and that the cell is currently empty.
        Clients must ensure these preconditions prior to calling this.

        Args:
            row: The row index.
            col: The column index.
            player: The player placing their stone.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Checks if all cells in the board are filled.

        Returns:
            True if no cells are empty, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Returns a deep copy of the internal board representation.

        Useful for inspection or external observation.

        Returns:
            A nested list representing the current board state.
        """
        return [row[:] for row in self.grid]