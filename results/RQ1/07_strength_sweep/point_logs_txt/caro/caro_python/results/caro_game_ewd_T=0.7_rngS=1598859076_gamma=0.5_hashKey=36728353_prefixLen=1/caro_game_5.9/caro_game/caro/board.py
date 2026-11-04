"""Board representation and operations for the Caro game.

This module implements the Board class which manages the 15x15 grid
used in Caro game play. The board stores player positions and provides
methods to query and update game state.
"""

# The module follows the domain decomposition where foundational types like
# board are pure entities and must not import from engines or entrypoints.
# This ensures clean dependency structure and prevents cyclic imports.

__all__ = ["Board"]

from typing import List, Optional, final

from .types import Player


@final
class Board:
    """Represents the playing board for a Caro game.

    A 15x15 grid that stores the current state of the game. Each cell can
    contain a Player (X or O) or None indicating an unoccupied cell.

    Args:
        size (int): The width and height of the square board, defaults to 15.
    """

    def __init__(self, size: int = 15) -> None:
        if size < 1:
            raise ValueError("Board size must be positive")

        self._size: final[int] = size
        # Initialize board with None values (empty cells)
        self._grid: final[List[List[Optional[Player]]]] = [
            [None] * size for _ in range(size)
        ]

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Gets the player at the specified coordinates.

        Args:
            row (int): The row coordinate.
            col (int): The column coordinate.

        Returns:
            Optional[Player]: The player at the position, or None if unoccupied.

        Raises:
            AssertionError: If the position is not in bounds (shouldn't happen).
        """
        assert self.in_bounds(row, col), f"Cell at ({row}, {col}) is out of bounds"
        return self._grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Places a player marker at the specified coordinates.

        Args:
            row (int): The row coordinate.
            col (int): The column coordinate.
            player (Player): The player placing their marker.

        Raises:
            AssertionError: If the position is not in bounds or cell is not empty
                            (shouldn't happen).
        """
        assert self.in_bounds(row, col), f"Cell at ({row}, {col}) is out of bounds"
        assert self.is_empty(row, col), f"Cell at ({row}, {col}) is already occupied"

        self._grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the specified coordinates are within the board dimensions.

        Args:
            row (int): The row coordinate.
            col (int): The column coordinate.

        Returns:
            bool: True if both coordinates are within valid board indices.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified coordinates are empty.

        Args:
            row (int): The row coordinate.
            col (int): The column coordinate.

        Returns:
            bool: True if the specified coordinate contains None.
        """
        return self.get_cell(row, col) is None

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            bool: True if every cell contains a Player (no None values),
                  False otherwise.
        """
        return all(cell is not None for row in self._grid for cell in row)

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Creates a deep copy of the internal grid representation.

        This allows external access to current board state without
        exposing internal references which could lead to unexpected mutations.

        Returns:
            List[List[Optional[Player]]]: Deep copy of the board grid
        """
        return [row[:] for row in self._grid]