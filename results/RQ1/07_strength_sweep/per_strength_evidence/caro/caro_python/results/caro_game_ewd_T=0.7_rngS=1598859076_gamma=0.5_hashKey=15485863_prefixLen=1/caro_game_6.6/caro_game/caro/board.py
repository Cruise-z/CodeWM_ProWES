"""Board representation and operations for the Caro game."""

from typing import List, Optional
from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of size x size, initially empty.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the given size.

        Args:
            size: The width and height of the square board. Must be >= 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1.")
        
        self.size: int = size
        # Create an empty grid filled with None values
        self.grid: List[List[Optional[Player]]] = [
            [None] * size 
            for _ in range(size)
        ]

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the occupant of a cell at the given coordinates.

        Args:
            row: The row coordinate (zero-indexed).
            col: The column coordinate (zero-indexed).

        Returns:
            The player occupying the cell, or None if it's empty.

        Precondition:
            The caller must ensure row and col are within valid bounds.
        """
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player's stone in the specified cell.

        Args:
            row: The row coordinate where the stone is placed.
            col: The column coordinate where the stone is placed.
            player: The player placing the stone.

        Precondition:
            The caller must ensure row and col are valid coordinates
            and that the cell is currently empty.
        """
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a cell is within the boundaries of the board.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if (row, col) represents a valid cell on the board;
            False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell is currently unoccupied.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if (row, col) is within the board and unoccupied.
            Raises IndexError if coords are out of bound.

        Precondition:
            The caller must ensure row and col are valid coordinates
        """
        return self.get_cell(row, col) is None

    def is_full(self) -> bool:
        """Check if all cells in the grid have been occupied.

        Returns:
            True if every cell contains a player stone.
        """
        # Iterate through all cells in the grid.
        # Returns False immediately if any is None.
        # Returns True if we've gone through all cells without returning early.
        return all(
            self.get_cell(r, c) is not None
            for r in range(self.size)
            for c in range(self.size)
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Return a deep copy of the internal representation of the grid.
        
        Returns:
            A new nested list representing current state of the grid.
        """
        return [row[:] for row in self.grid]