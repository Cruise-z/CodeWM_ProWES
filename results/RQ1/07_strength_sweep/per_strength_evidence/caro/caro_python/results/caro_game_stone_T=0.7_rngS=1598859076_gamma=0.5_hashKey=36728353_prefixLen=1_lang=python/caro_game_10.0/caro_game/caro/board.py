"""Board representation and operations for Caro game.

The Board class manages the 15x15 grid (by default) and provides
methods for checking boundaries, occupancies, and fullness.
"""

from typing import List, Optional, cast

from .types import Player


class Board:
    """Board representation for Caro game.

    A mutable grid that stores player positions and provides
    helper functions for game logic.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a board of given size.

        Args:
            size: Width and height of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be positive")
        self.size = size
        # Initialize an empty board with None values
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if coordinates are within valid board dimensions.

        Args:
            row: Vertical coordinate (0-based index).
            col: Horizontal coordinate (0-based index).

        Returns:
            True if both indices are within [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player currently at the specified coordinates.

        Args:
            row: Vertical coordinate (0-based index).
            col: Horizontal coordinate (0-based index).

        Returns:
            Player occupying the position, or None if unoccupied.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified coordinates are empty.

        Args:
            row: Vertical coordinate (0-based index).
            col: Horizontal coordinate (0-based index).

        Returns:
            True if the position is None, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player marker at the specified coordinates.

        Args:
            row: Vertical coordinate (0-based index).
            col: Horizontal coordinate (0-based index).
            player: Player to place on this cell.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of range for board")
        if not self.is_empty(row, col):
            raise ValueError("Cannot place player in an occupied position")

        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Determine if all cells on board are populated.

        Returns:
             True if every position contains either Player.X or Player.O,
             False otherwise.
        """
        for row in self.grid:
            for cell in row:
                if cell is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create an independent copy (deep copy) representation as an matrix.

        Useful for inspecting or serialising board states.

        This returns a list of list of players or Nones, preserving the
         original.

        Returns:
             Deep copy matrix representation.
        """
        return [row[:] for row in self.grid]