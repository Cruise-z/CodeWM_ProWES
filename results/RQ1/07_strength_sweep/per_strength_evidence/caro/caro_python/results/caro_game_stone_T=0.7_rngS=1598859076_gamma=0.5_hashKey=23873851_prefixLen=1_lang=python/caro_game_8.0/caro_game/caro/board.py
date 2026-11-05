"""Board representation and operations for the Caro game."""

from typing import List, Optional, Union


class Board:
    """Represents the game board for Caro.

    The board is a square grid of specified size, initially all cells
    are empty (None).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the Board with a given size.

        Args:
            size: The number of rows and columns in the square board.
                Must be >= 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")

        self.size = size
        # Initialize grid with None representing empty cells
        self.grid: List[List[Optional[str]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given row and col coordinates are within the board.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if both indexes are non-negative and less than the
                board's size in respective dimension.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[str]:
        """Retrieve the content (player) of a cell.

        Requires that row and col are in-bounds.

        Args:
            row: Row of requested cell.
            col: Column of requested cell.

        Returns:
            Player if cell is occupied, otherwise None.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Determine if a cell is unoccupied.

        Requires that row and col are in-bounds.

        Args:
            row: Row of requested cell.
            col: Column of requested cell.

        Returns:
            True if cell is None, False if already occupied.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: str) -> None:
        """Set a cell to a player.

        Requires that row and col are in-bounds and cell is currently empty.

        Args:
            row: Target cell row.
            col: Target cell col.
            player: Player identifier (typically 'X' or 'O')
        """
        # Pre-condition check
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of board bounds.")
        if not self.is_empty(row, col):
            raise IndexError("Cell is already occupied.")

        # Actual operation
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Determine if the entire board is full.

        Returns:
            True if no cells in grid are None, False if found empty ones.
        """
        return not any(None in row for row in self.grid)

    def to_matrix(self) -> List[List[Optional[str]]]:
        """Produce a deep copy of board's grid.

        Returns:
            A new list-of-list that represents current state of board,
            suitable for external observation without affecting internal
                state.
        """
        # Creating a deep copy of nested list
        return [row[:] for row in self.grid]