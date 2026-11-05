"""Board representation and operations for the Caro game."""

from typing import List, Optional, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of specified size, initially filled with None
    values indicating empty cells. Players can place stones on empty cells.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The number of rows and columns in the square board.
                  Must be >= 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")

        self.size: int = size
        # Initialize grid with None to represent empty cells
        self.grid: List[List[Optional["Player"]]] = [
            [None] * self.size for _ in range(self.size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both row and col are within valid range [0, size).
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional["Player"]:
        """Get the player occupying the specified cell.

        Requires that (row, col) are in-bounds.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The Player who occupies this cell, or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Determine if the specified cell is currently unoccupied.

        Requires that (row, col) are in-bounds.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell at (row, col) contains None.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: "Player") -> None:
        """Place a player's stone in the specified cell.

        Requires that (row, col) are in-bounds and the cell is currently empty.

        Args:
            row: The row index where the stone will be placed.
            col: The column index where the stone will be placed.
            player: The player whose stone to place.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Determine if the entire board is occupied.

        Returns:
            True if no cell in the grid is None.
        """
        return all(cell is not None for row in self.grid for cell in row)

    def to_matrix(self) -> List[List[Optional["Player"]]]:
        """Produce a deep copy of the current grid state.

        Returns:
            A new 2D list mirroring the current state of the board.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]