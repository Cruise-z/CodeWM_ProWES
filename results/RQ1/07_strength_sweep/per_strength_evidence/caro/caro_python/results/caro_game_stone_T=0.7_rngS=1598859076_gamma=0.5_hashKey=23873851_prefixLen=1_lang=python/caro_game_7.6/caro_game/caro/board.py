"""Board representation and operations for the Caro game."""

from typing import List, Optional, Union


class Board:
    """Represents the game board for Caro.

    The board is a square grid of size x size, initially filled with None
    values. Each cell can contain a Player (X or O) or None if empty.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the Board with a given size.

        Args:
            size: The size of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")

        self.size: int = size
        # Initialize grid with None values
        self.grid: List[List[Optional[str]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given row and col coordinates are within the board bounds.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if both row and col are within valid range [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[str]:
        """Get the content of a cell at given row and col.

        Requires that row and col are in-bounds.

        Args:
            row: Row index.
            col: Column index.

        Returns:
            Player (X or O) if the cell is occupied, None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell at given row and col is empty.

        Requires that row and col are in-bounds.

        Args:
            row: Row index.
            col: Column index.

        Returns:
            True if the cell is None, False if already occupied.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: str) -> None:
        """Set a cell at given row and col to a player.

        Requires that row and col are in-bounds and the cell is currently empty.

        Args:
            row: Row index.
            col: Column index.
            player: Player identifier (X or O).
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds")

        if not self.is_empty(row, col):
            raise IndexError("Cell is already occupied")

        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Determine if the entire board is full.

        Returns:
            True if no cells in grid are None, False if some are empty.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[str]]]:
        """Provide a deep copy of the grid for external observation.

        Returns:
            A new 2D list with same contents as internal grid.
        """
        # Perform a deep copy of nested lists
        return [row[:] for row in self.grid]