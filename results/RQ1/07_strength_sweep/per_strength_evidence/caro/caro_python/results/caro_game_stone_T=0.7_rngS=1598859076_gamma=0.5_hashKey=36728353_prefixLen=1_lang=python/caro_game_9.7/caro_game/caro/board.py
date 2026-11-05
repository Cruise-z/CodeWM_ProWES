"""Board representation and operations for Caro game.

The Board class manages a grid-based game state, providing methods
for checking boundaries, cell occupancy, and detecting when the board
is full. The implementation is designed to be immutable in terms of
its API surface, with internal state updates handled through controlled
methods.
"""

from typing import List, Optional, Tuple
from .types import Player


class Board:
    """Represents the playing area for a Caro game.

    A mutable grid-based gameboard with size n x n. Provides operations
    for checking if a given position is valid, getting and setting cell
    contents, and detecting when the board is full.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a board of given size.

        Args:
            size: Width and height of the square board. Must be >= 1.

        Raises:
            ValueError: If size is not a positive integer.
        """
        if size < 1:
            raise ValueError("Board size must be a positive integer.")
        
        self.size: int = size
        # Initialize an empty board with None values
        self._grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    
    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a given row/column coordinate lies inside the board.

        Args:
            row: Vertical index (0-based from top) to check.
            col: Horizontal index (0-based from left) to check.

        Returns:
            True if both indices are within valid ranges [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size


    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player who owns a given cell, if occupied.

        Args:
            row: Vertical index (0-based from top).
            col: Horizontal index (0-based from left).

        Raises:
            IndexError: If the specified coordinates are invalid (out of range).
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell at ({row}, {col}) is not in bounds for board of size {self.size}")
        return self._grid[row][col]


    def is_empty(self, row: int, col: int) -> bool:
        """Determine whether a given cell is not occupied by any player.

        Args:
            row: Vertical index (0-based from top) to check.
            col: Horizontal index (0-based from left) to check.

        Raises:
            IndexError: If the specified coordinates are invalid (out of range).
        """
        return self.get_cell(row, col) is None


    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Assign a given cell to belong to this particular player.

        Args:
            row: Vertical index (0-based from top) to update.
            col: Horizontal index (0-based from left) to update.
            player: Player identifier to place in this cell.

        Raises:
            IndexError: If the specified coordinates are invalid (out of range).
            ValueError: If the specified coordinates are NOT EMPTY.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell at ({row}, {col}) is not in bounds for board of size {self.size}")
        if not self.is_empty(row, col):
            raise ValueError(
                f"Cannot set cell ({row}, {col}) because it is already occupied by {self.get_cell(row, col).name}"
            )
        self._grid[row][col] = player


    def is_full(self) -> bool:
        """Check if all cells on this board are populated by players.

        Iterates to find at least a single empty cell and returns False if found.

        Returns:
             True if all cells are populated, False otherwise.
        """
        for row in self._grid:
            if None in row:
                return False
        return True


    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Provide a deep copy snapshot of the internal grid matrix.

        This is needed to give external clients access to current board content
         without compromising immutability.

        Important: Return value should not be mutated directly by external clients.

        Returns:
             Deep copy (shallow list, deep inner list) representing current board content.
        """
        return [row[:] for row in self._grid]