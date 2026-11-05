"""Board representation and operations for the Caro game."""

from typing import List, Optional, Tuple

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of a specified size (default 15x15) where each cell
    can be empty (None) or occupied by a Player (X or O).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the given size.

        Args:
            size: The dimension of the square board (default 15).

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size: int = size
        # Initialize the grid with None values (empty cells)
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the coordinates are valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying the specified cell.

        Precondition: The cell coordinates must be within bounds.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            The Player occupying the cell, or None if the cell is empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Precondition: The cell coordinates must be within bounds.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the cell is empty, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified cell to be occupied by the given player.

        Precondition: The cell coordinates must be within bounds and empty.

        Args:
            row: The row index.
            col: The column index.
            player: The player to place on the board.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if the board is completely filled, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board's grid.

        Returns:
            A new 2D list representing the current state of the board.
        """
        # Create a deep copy of the grid to prevent external mutation
        return [row[:] for row in self.grid]