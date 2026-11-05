"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board as a square grid.

    The board is initialized with a given size (default 15x15) and
    stores player references in cells. Cells are initially set to None,
    indicating they are empty.

    Attributes:
        size: The dimension of the square board (size x size).
        grid: A 2D list representing the board state.
    """

    def __init__(self, size: int = 15) -> None:
        """Initializes the board with a given size.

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
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Checks if the given row and column indices are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both indices are within valid range, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieves the player occupying the specified cell.

        Requires that the cell indices are within bounds.

        Args:
            row: The row index of the cell to retrieve.
            col: The column index of the cell to retrieve.

        Returns:
            The Player who occupies this cell or None if empty.

        Raises:
            IndexError: If the cell indices are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell coordinates are out of bounds")

        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Determines if the specified cell is currently unoccupied.

        Requires that the cell indices are within bounds.

        Args:
            row: The row index of the cell to check.
            col: The column index of the cell to check.

        Returns:
            True if the cell is unoccupied (contains None), False otherwise.

        Raises:
            IndexError: If the cell indices are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell coordinates are out of bounds")

        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Places the specified player in the indicated cell.

        Requires that the cell indices are within bounds and that the cell is currently empty.

        Args:
            row: The row index where the player should be placed.
            col: The column index where the player should be placed.
            player: The player (X or O) to place on the board.

        Raises:
            IndexError: If the cell indices are out of bounds.
            ValueError: If the cell at row, col is already occupied.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell coordinates are out of bounds")

        if not self.is_empty(row, col):
            raise ValueError(f"Cannot place {player} at ({row}, {col}) because cell is already occupied.")

        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Determines if the entire board is filled with players' stones.

        Returns:
            True if no cells contain None, meaning the board is full, false otherwise.
        """
        # Check all cells in grid
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Returns a deep copy of the current grid state.

        Returns:
            A new 2D list mirroring the current state of the grid.
        """
        # Perform a deep copy of the grid
        return [row[:] for row in self.grid]