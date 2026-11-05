"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for the Caro game.

    The board is a square grid of a specified size (default is 15x15),
    initialized with empty cells represented as None.
    """

    def __init__(self, size: int = 15) -> None:
        """Initializes the board with empty cells.

        Args:
            size: The size of the square board (must be >= 1).

        Raises:
            ValueError: If the size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size = size
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Checks if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the coordinates are valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Gets the player at the specified position on the board.

        Assumes the coordinates are valid (within boundaries).
        The caller is expected to ensure coordinates are valid before calling.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            The player at that position (Player.X or Player.O), or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Checks if a specific cell is empty.

        Assumes the coordinates are valid (within boundaries).
        The caller is expected to ensure coordinates are valid before calling.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the cell contains no player, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Places a player's stone at a specified position.

        Assumes the coordinates are valid and that the cell is currently empty,
        i.e., the caller has checked in_bounds() and is_empty() prior to this call.

        Args:
            row: The row index where the stone is to be placed.
            col: The column index where the stone is to be placed.
            player: The player placing the stone (Player.X or Player.O).
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Checks if all cells in the board are filled.

        Returns:
            True if no cells are empty (None), False otherwise.
        """
        for row in self.grid:
            if any(cell is None for cell in row):
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Returns a deep copy of the internal board representation.

        Useful for observers that need a snapshot of the current board
        without modifying the underlying data.

        Returns:
            A deep copy of the grid (list of lists of Players or Nones).
        """
        return [row[:] for row in self.grid]