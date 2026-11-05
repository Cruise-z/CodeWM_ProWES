"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board as a square grid.

    The board is initialized with a given size (default 15x15) and
    stores player references in cells. Cells are initially empty (None).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The size of the square board (must be >= 1).

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size: int = size
        # Initialize grid with None values
        self.grid: List[List[Optional[Player]]] = [
            [None] * self.size for _ in range(self.size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given position is within the board boundaries.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if the position is valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying the specified cell.

        Requires that the position is within bounds.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            Player who occupies the cell or None if empty.

        Raises:
            IndexError: If the position is out-of-bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell position out-of-bounds")
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Determine if the specified cell is empty.

        Requires that the position is within bounds.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            True if the cell is empty, False otherwise.

        Raises:
            IndexError: If the position is out-of-bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell position out-of-bounds")
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified cell to be occupied by the given player.

        Requires that the position is within bounds and the cell is currently empty.

        Args:
            row: Row index of the cell to set.
            col: Column index of the cell to set.
            player: Player who will occupy this cell.

        Raises:
            IndexError: If the position is out-of-bounds.
            ValueError: If the cell is already occupied.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell position out-of-bounds")

        if not self.is_empty(row, col):
            raise ValueError("Cannot set a cell that is already occupied")

        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Determine if the board is completely filled.

        Returns:
            True if no cells are empty, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Return a deep copy of the internal grid representation.

        This is useful for external observation without modifying internal state.

        Returns:
            A new 2D list with the same structure and contents as the grid.
        """
        # Create a deep copy of the grid
        matrix: List[List[Optional[Player]]] = []
        for row in self.grid:
            new_row: List[Optional[Player]] = row.copy()
            matrix.append(new_row)
        return matrix