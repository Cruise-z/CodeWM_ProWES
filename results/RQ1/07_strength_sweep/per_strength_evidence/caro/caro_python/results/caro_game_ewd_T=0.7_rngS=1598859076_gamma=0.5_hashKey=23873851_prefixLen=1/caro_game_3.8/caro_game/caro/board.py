"""Board representation and operations for the Caro game."""

from typing import List, Optional, Union

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of specified size, initially filled with None
    values representing empty cells. Players can occupy cells with their stones.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The size of the square board (default is 15).
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size: int = size
        # Initialize grid with None values
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the position is valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying the specified cell.

        Requires that the cell is within bounds.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player occupying the cell or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Requires that the cell is within bounds.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player in the specified cell.

        Requires that the cell is within bounds and empty.

        Args:
            row: The row index of the cell to set.
            col: The column index of the cell to set.
            player: The player whose stone to place.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled.

        Returns:
            True if no cells are empty, False otherwise.
        """
        return all(cell is not None for row in self.grid for cell in row)

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Return a deep copy of the board's grid as a nested list.

        Returns:
            A new nested list with the same values as the internal grid.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]