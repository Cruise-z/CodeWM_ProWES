"""Board representation and operations for the Caro game.

This module implements the Board class which manages the game grid,
providing methods to check bounds, query cell occupancy, and manage
the game state through placement of player stones.

The board operates on a size x size grid (default 15x15), tracking
player positions with None indicating empty cells.
"""

# The module follows the domain decomposition where foundational
# board operations are pure and independent from engine logic.
# This ensures clean dependency structure and prevents cyclic imports.

__all__ = ["Board"]

from typing import List, Optional, final

from .types import Player


@final
class Board:
    """Represents the game board with size and cell state management.

    The Board maintains a grid of player positions (Player or None for empty)
    for a specified board size. Methods are provided to query and update
    individual cell state while checking boundaries.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new empty board of given size.

        Args:
            size (int): The width and height of the square board, must be >= 1.
                        Defaults to 15 (standard Caro size).

        Raises:
            ValueError: If size < 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")
        self._size: final[int] = size
        # Initialize board with None values (empty cells)
        self._grid: final[List[List[Optional[Player]]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a given position is within the board dimensions.

        Args:
            row (int): The row coordinate to check.
            col (int): The column coordinate to check.

        Returns:
            bool: True if both coordinates are within valid bounds [0, size), False otherwise.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player currently at a given position.

        This method requires that the position is in bounds, and it's the caller's responsibility to verify that.

        Args:
            row (int): The target row coordinate.
            col (int): The target column coordinate.

        Returns:
            Optional[Player]: The player who owns the position, or None if the cell is empty.

        Raises:
            IndexError: If the position is not in bounds, although this shouldn't occur if in_bounds() is checked.
        """
        return self._grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Determine whether a given cell on the board is empty.

        This requires that the position is in bounds, and it's the caller's responsibility to verify that.

        Args:
            row (int): The target row coordinate.
            col (int): The target column coordinate.

        Returns:
            bool: True if the position is None (empty), False otherwise.
        """
        return self._grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player marker at the specified board position.

        This requires that the position is in bounds and empty, and it's the caller's responsibility to verify that.

        Args:
            row (int): The target row coordinate.
            col (int): The target column coordinate.
            player (Player): The player identifier to place on the board.

        Raises:
            IndexError: If the position is not in bounds, although this shouldn't occur if in_bounds() and is_empty() checks are done first.
            ValueError: If the position is not actually empty, although this shouldn't occur if in_bounds() and is_empty() checks are done first.
        """
        if self._grid[row][col] is not None:
            # Although this could raise an assertion error if preconditions are met wrong,
            # it's safer to explicitly enforce this contract here.
            raise ValueError("Cannot set non-empty cell")
        self._grid[row][col] = player

    def is_full(self) -> bool:
        """Check whether all cells on the board are occupied by players.

        Returns:
            bool: True if every position is non-empty ('X' or 'O'), False otherwise.
        """
        return all(all(cell is not None for cell in row) for row in self._grid)

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Provide a deep copy of the internal grid representation for inspection.

        This allows external consumers (like game viewers or analysis tools) to
        observe the board without directly mutating internal state.

        Returns:
            List[List[Optional[Player]]]: A new matrix with the current board state.
        """
        return [row[:] for row in self._grid]

    @property
    def size(self) -> int:
        """Retrieve the board dimension.

        Returns:
            int: The size (width/height) of the square board.
        """
        return self._size