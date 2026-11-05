"""Board representation and operations for the Caro game."""

from typing import List, NoReturn

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of given size initialized with None values,
    indicating empty cells. Players can place their stones on empty cells.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board. Must be positive.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size = size
        # Initialize grid with None values representing empty cells
        self.grid: List[List[Player | None]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both row and col are within valid range [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Player | None:
        """Get the player occupying the specified cell.

        Requires that the given coordinates are within bounds.
        Clients must ensure in_bounds() returns True before calling this method.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            The player occupying the cell or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Requires that the given coordinates are within bounds.
        Clients must ensure in_bounds() returns True before calling this method.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            True if the cell is empty (contains None), False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified cell to be occupied by the given player.

        Requires that the given coordinates are within bounds and the cell is empty.
        Clients must ensure in_bounds() and is_empty() return True before calling this method.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.
            player: The player who places their stone.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if no cell contains None, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Player | None]]:
        """Get a deep copy of the internal grid representation.

        Returns:
            A new 2D list containing the same values as the internal grid.
        """
        return [row[:] for row in self.grid]