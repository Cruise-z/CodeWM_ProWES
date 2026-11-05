"""Board representation and operations for the Caro game."""

from typing import List, NoReturn

from .types import Player


class Board:
    """Represents the game board for the Caro game."""

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The width and height of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size = size
        # Initialize grid with None values representing empty cells
        self.grid: List[List[Player | None]] = [[None for _ in range(size)] for _ in range(size)]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if both row and col are within valid range [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Player | None:
        """Get the content of a specific cell.

        Requires the given coordinates to be in bounds.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            Player enum representing the occupant, or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a specific cell is empty.

        Requires the given coordinates to be in bounds.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            True if the cell is empty (None), False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a cell to contain a player's stone.

        Requires the given coordinates to be in bounds and the cell to be empty.

        Args:
            row: Row index of the cell to update.
            col: Column index of the cell to update.
            player: Player enum representing the player making the move.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board has no empty cells.

        Returns:
            True if every cell contains a Player enum, False otherwise.
        """
        return all(cell is not None for row in self.grid for cell in row)

    def to_matrix(self) -> List[List[Player | None]]:
        """Get a deep copy of the board state as a 2D list.

        Returns:
            A new 2D list containing the same contents as the internal grid.
        """
        return [row[:] for row in self.grid]