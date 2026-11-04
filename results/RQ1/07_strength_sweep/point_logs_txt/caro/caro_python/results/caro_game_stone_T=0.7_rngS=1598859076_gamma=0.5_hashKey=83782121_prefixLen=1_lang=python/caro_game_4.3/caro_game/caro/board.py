"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of specified size, with each cell either
    containing a player's mark or being empty.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the given size.

        Args:
            size: The size of the square board (default is 15).
                  Must be greater than or equal to 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size: int = size
        # Initialize an empty grid with None values
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if the coordinates are within the board, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at the given coordinates.

        This method assumes the coordinates are within bounds.
        If coordinates are out of bounds, behavior is undefined.

        Args:
            row: The row coordinate.
            col: The column coordinate.

        Returns:
            The player at the given position, or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the cell at the given coordinates is empty.

        This method assumes the coordinates are within bounds.
        If coordinates are out of bounds, behavior is undefined.

        Args:
            row: The row coordinate.
            col: The column coordinate.

        Returns:
            True if the cell is empty, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the cell at the given coordinates to the specified player.

        This method assumes the coordinates are within bounds and the cell is empty.
        If these assumptions are not met, behavior is undefined.

        Args:
            row: The row coordinate.
            col: The column coordinate.
            player: The player to set the cell to.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with players' marks.

        Returns:
            True if the board is full, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the board grid.

        Returns:
            A new list of lists representing the board state.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]