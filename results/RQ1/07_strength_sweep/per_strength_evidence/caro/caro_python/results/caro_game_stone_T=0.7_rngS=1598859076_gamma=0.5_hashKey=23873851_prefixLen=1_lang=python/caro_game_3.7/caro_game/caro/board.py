"""Board representation and operations for the Caro game."""

from typing import List, Optional, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of specified size, initially filled with None values
    indicating empty cells. Players can place stones on empty cells.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size = size
        # Initialize grid with None representing empty cells
        self.grid: List[List[Optional['Player']]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if both row and col are within valid range [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional['Player']:
        """Get the player occupying the cell at the specified position.

        Assumes the position is within bounds. Should be checked with in_bounds().

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            Player who occupies this cell, or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the cell at the specified position is empty.

        Assumes the position is within bounds. Should be checked with in_bounds().

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            True if the cell is None (empty), False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """Set the player at the specified position.

        Assumes the position is within bounds and empty. Should be checked with
        in_bounds() and is_empty().

        Args:
            row: Row index of the cell.
            col: Column index of the cell.
            player: Player to place on this cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with stones.

        Returns:
            True if no cells are empty, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional['Player']]]:
        """Create a deep copy of the board's grid.

        Returns:
            A new 2D list with the same contents as the internal grid.
        """
        # Return a deep copy of the grid
        return [row[:] for row in self.grid]