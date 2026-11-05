"""Board representation and operations for the Caro game."""

from typing import List, Optional, cast

from .types import Player


class Board:
    """Represents the game board as a square grid."""

    def __init__(self, size: int = 15) -> None:
        """Initializes the board with a given size.

        Args:
            size: The size of the square board (default is 15).
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size: int = size
        # Initialize grid with None values
        self.grid: List[List[Optional[Player]]] = [
            [None] * self.size for _ in range(self.size)
        ]

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieves the player at a specified position.

        Requires that the position is within bounds.
        This method doesn't check bounds; caller ensures validity.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            The player occupying the cell or None if empty.
        """
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Sets the player at a specified position.

        Requires that the position is within bounds and the cell is empty.
        This method doesn't check bounds or emptiness; caller ensures validity.

        Args:
            row: The row index.
            col: The column index.
            player: The player to place.
        """
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Checks if a given position is within the board boundaries.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the position is valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Checks if a given position is currently unoccupied.

        Requires that the position is within bounds.
        This method doesn't check bounds; caller ensures validity.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the cell is empty, False otherwise.
        """
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Determines if all cells on the board are occupied.

        Returns:
            True if the board is full, False otherwise.
        """
        # Check each row to see if any None remains
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Returns a deep copy of the internal grid representation.

        Returns:
            A new 2D list mirroring the current state of the board.
        """
        # Using list comprehension to create a deep copy of nested lists
        return [row[:] for row in self.grid]