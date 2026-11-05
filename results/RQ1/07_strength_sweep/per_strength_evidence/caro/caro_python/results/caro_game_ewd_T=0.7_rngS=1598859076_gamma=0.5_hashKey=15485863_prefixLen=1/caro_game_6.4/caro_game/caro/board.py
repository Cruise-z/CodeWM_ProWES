"""Board representation and operations for the Caro game."""

from typing import List, Optional
from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of size x size, initially empty.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the given size.

        Args:
            size: The width and height of the square board. Must be >= 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1.")
        
        self.size: int = size
        # Create an empty grid filled with None values
        self.grid: List[List[Optional[Player]]] = [
            [None] * size 
            for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a position is within the bounds of the board.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if (row, col) is within the board boundaries, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the value of the cell at the specified coordinates.

        Requires that the coordinates are valid (checked via in_bounds).

        Args:
            row: The row coordinate to query.
            col: The column coordinate to query.

        Returns:
            The player occupying the cell, or None if it's empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell is currently unoccupied.

        Requires that the coordinates are valid.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if the cell is None (unoccupied), False otherwise.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player's marker onto an empty cell at the specified coordinates.

        Requires that:
         - the coordinates are valid
         - the cell is currently unoccupied (checked via is_empty)
         
        Args:
            row: The row coordinate to update.
            col: The column coordinate to update.
            player: The player whose marker should be placed.
        """
        # These preconditions should be validated in the calling function
        # to ensure correctness
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells in the grid have been filled.

        Returns:
            True if there are no empty cells, False otherwise.
        """
        return all(
            self.get_cell(row, col) is not None
            for row in range(self.size)
            for col in range(self.size)
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the internal grid representation.

        Returns:
            A new list of lists representing a snapshot of the board."""
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]