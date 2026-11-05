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

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a position is within the bounds of the board.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if (row, col) is within the board boundaries, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the value of the cell at the specified coordinates.

        Requires that the coordinates are valid (checked via in_bounds).

        Args:
            row: The row coordinate to query.
            col: The column coordinate to query.

        Returns:
            The player occupying the cell, or None if it's empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell is currently unoccupied.

        Requires that the coordinates are valid (checked via in_bounds).

        Args:
            row: The row coordinate to query.
            col: The column coordinate to query.

        Returns:
            True if the cell is unoccupied (contains None), False otherwise.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player token at the specified coordinates.

        Requires that:
        - The coordinates are valid
        - The cell is currently empty

        Args:
            row: The row coordinate to set.
            col: The column coordinate to set.
            player: The player whose token will be placed.
        """
        # These preconditions should be validated at higher levels (like CaroGame),
        # but we document them here as a contract.
        # The caller must guarantee in_bounds and is_empty
        # We'll assume correctness to keep this implementation simple,
        # though in robust production environments, assertions would be added
        
        # Set cell as claimed by a player
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells in the grid have been filled.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        # Iterate through all cells in the grid and check if any is None
        # A board can become full when all cells are occupied
        return all(
            row[col] is not None 
            for row in self.grid 
            for col in range(len(row))
        )
    
    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Return a deep copy of the internal representation of the grid as a list.

        Returns:
            A new list containing the state of the grid.
        """
        # Create new list structure to prevent mutation of the original board internally.
        # The outer list is a copy of the rows, the inner lists represent rows.
        return [row[:] for row in self.grid]