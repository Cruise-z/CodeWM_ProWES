"""Board representation and operations for the Caro game."""

from typing import List, Optional, Union

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of specified size, initially filled with None values
    indicating empty cells. Players can occupy these cells with their stones.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The number of rows and columns in the square board.
                  Must be positive.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size: int = size
        # Initialize grid with None values
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying a cell at given coordinates.

        Assumes the cell is within bounds.

        Args:
            row: Row index (0-based)
            col: Column index (0-based)

        Returns:
            Player who occupies this cell or None if empty
        """
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a cell to a player.

        Assumes the cell is within bounds and empty.

        Args:
            row: Row index (0-based)
            col: Column index (0-based)
            player: Player to place on this cell
        """
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check whether the given coordinates are within the board boundaries.

        Args:
            row: Row index (0-based)
            col: Column index (0-based)

        Returns:
            True if both row and col are in valid range, false otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Check whether a cell at given coordinates is currently unoccupied.

        Assumes the cell is within bounds.

        Args:
            row: Row index (0-based)
            col: Column index (0-based)

        Returns:
            True if the cell at given position is None, false otherwise.
        """
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Determine if the entire board is occupied.

        Returns:
            True if no cell in grid is None, false otherwise.
        """
        # Check all cells in grid
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Produce a deep copy of the current grid state.

        Returns:
            A new 2d list mirroring the grid structure
        """
        # Using list comprehension to create a deep copy of nested list
        return [row[:] for row in self.grid]