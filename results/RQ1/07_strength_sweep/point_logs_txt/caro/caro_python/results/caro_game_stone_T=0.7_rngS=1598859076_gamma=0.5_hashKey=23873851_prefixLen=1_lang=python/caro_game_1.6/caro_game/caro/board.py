"""Board representation and operations for the Caro game."""

from typing import List, Optional, cast

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of size x size, initialized with None values
    representing empty cells. Players can occupy cells with 'X' or 'O'.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board. Must be >= 1.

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

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both row and col are within valid range [0, size).
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying the specified cell.

        Requires that the cell is within bounds. Callers are responsible
        for ensuring bounds checking.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player ('X' or 'O') if the cell is occupied, otherwise None.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Requires that the cell is within bounds. Callers are responsible
        for ensuring bounds checking.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell contains None, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified cell to be occupied by the given player.

        Requires that the cell is within bounds and currently empty.
        Callers are responsible for ensuring these preconditions.

        Args:
            row: The row index of the cell to set.
            col: The column index of the cell to set.
            player: The player ('X' or 'O') to place in the cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board has no empty cells remaining.

        Returns:
            True if all cells contain a player, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board's grid for external observation.

        Returns:
            A new 2D list with the same values as the internal grid.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]