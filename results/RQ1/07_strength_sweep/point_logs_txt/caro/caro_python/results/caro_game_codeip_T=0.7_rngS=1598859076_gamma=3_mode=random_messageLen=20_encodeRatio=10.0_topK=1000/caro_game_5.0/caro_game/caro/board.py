"""Board representation and operations for the Caro game."""

from typing import List, Final

from .types import Player


class Board:
    """A 15x15 grid representing the Caro game board."""

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with given size.

        Args:
            size: The dimension of the square board. Must be >= 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size: Final[int] = size
        self.grid: List[List[Player | None]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the coordinates are valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Player | None:
        """Get the player at the specified cell location.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player who occupies the cell or None if the cell is empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the cell at the specified location is empty.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty (contains None), False otherwise.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player at the specified cell location.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player to assign to the cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check whether all cells in the board are filled.

        Returns:
            True if the board contains no empty cells, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Player | None]]:
        """Return a copy of the internal grid representing the board state.

        Returns:
            A new two-dimensional list containing the same players as the original board.
        """
        # Create a deep copy to avoid mutation from the caller's side
        return [row[:] for row in self.grid]