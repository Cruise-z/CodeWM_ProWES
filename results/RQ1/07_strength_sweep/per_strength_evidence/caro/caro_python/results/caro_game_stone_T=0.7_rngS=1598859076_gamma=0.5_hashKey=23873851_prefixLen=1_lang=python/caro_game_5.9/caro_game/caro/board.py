"""Board representation and operations for the Caro game."""

from typing import List, Optional, Union


class Board:
    """Represents the game board for Caro.

    The board is a square grid of specified size, initially empty.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the Board with a given size.

        Args:
            size: The size of the square board (default is 15).

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size = size
        # Initialize grid with None values
        self.grid: List[List[Optional["Player"]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the position (row, col) is within the board boundaries.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if the position is valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional["Player"]:
        """Retrieve the player occupying the cell at (row, col).

        Requires that the position is within bounds.

        Args:
            row: Row index.
            col: Column index.

        Returns:
            Player who occupies the cell, or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Determine whether the cell at (row, col) is unoccupied.

        Requires that the position is within bounds.

        Args:
            row: Row index.
            col: Column index.

        Returns:
            True if the cell is empty, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: "Player") -> None:
        """Place a player's mark on the cell at (row, col).

        Requires that the position is within bounds and the cell is unoccupied.

        Args:
            row: Row index.
            col: Column index.
            player: Player who places the mark.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Determine if the entire board is occupied.

        Returns:
            True if no cells are empty, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional["Player"]]]:
        """Provide a deep copy of the grid for external observation.

        Returns:
            A new list-of-lists representing the current state of the board.
        """
        # Perform a deep copy of the grid
        return [row[:] for row in self.grid]