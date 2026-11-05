"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Representaion of the Caro game board.

    The board is a square grid of given size, which defaults to 15
    representing a standard Caro board configuration.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The edge length of the square board grid; must be >= 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1.")
        self.size = size
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying a board cell.

        Args:
            row: The row index of the cell (0-based).
            col: The column index of the cell (0-based).

        Returns:
            The player occupying the cell, or None if unoccupied.

        Raises:
            IndexError: If the coordinates are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError(
                f"Cell ({row}, {col}) is out of bounds for a {self.size}x{self.size} board."
            )
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a player to occupy a board cell.

        Args:
            row: The row index of the cell (0-based).
            col: The column index of the cell (0-based).
            player: The player to place on the cell.

        Raises:
            IndexError: If the coordinates are out of bounds.
            ValueError: If the cell isAlready occupied.
        """
        if not self.in_bounds(row, col):
            raise IndexError(
                f"Cell ({row}, {col}) is out of bounds for a {self.size}x{self.size} board."
            )
        if not self.is_empty(row, col):
            raise ValueError(
                f"Cannot set cell ({row}, {col}) because it is already occupied."
            )
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a board coordinate is within grid boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if row and col are valid indices for the board grid,
            False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a board cell is unoccupied.

        Args:
            row: The row index of the cell (0-based).
            col: The column index of the cell (0-based).

        Returns:
            True if the cell at (row, col) is None, False otherwise.

        Raises:
            IndexError: If the coordinates are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError(
                f"Cell ({row}, {col}) is out of bounds for a {self.size}x{self.size} board."
            )
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Check if the board has no empty cells remaining.

        Returns:
            True if all cells have players assigned, False otherwise.
        """
        return all(
            self.grid[row][col] is not None
            for row in range(self.size)
            for col in range(self.size)
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board'sinternal grid data.

        Returns:
            A new 2D list of Players or None, representing the board state.
        """
        return [row[:] for row in self.grid]