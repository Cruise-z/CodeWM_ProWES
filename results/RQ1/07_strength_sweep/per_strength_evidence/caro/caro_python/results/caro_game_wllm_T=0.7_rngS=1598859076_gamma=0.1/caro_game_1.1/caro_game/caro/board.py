"""Board representation and operations for the Caro game."""

from typing import List, Optional

from caro.types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of a specified size, initially filled with None values
    representing empty cells. Players can occupy cells with their pieces (X or O).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board (default is 15).

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size = size
        # Initialize grid with None values representing empty cells
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both row and col are within valid range [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying a specific cell.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player occupying the cell, or None if the cell is empty.

        Note:
            This method assumes that the coordinates are valid (within bounds).
            Callers are responsible for ensuring in_bounds() before calling this method.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a specific cell is empty.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty (contains None), False otherwise.

        Note:
            This method assumes that the coordinates are valid (within bounds).
            Callers are responsible for ensuring in_bounds() before calling this method.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a player to occupy a specific cell.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player to place on the cell.

        Note:
            This method assumes that the coordinates are valid (within bounds)
            and that the cell is empty. Callers are responsible for validation
            before calling this method.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if no empty cells remain on the board, False otherwise.
        """
        return all(cell is not None for row in self.grid for cell in row)

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board's internal grid.

        Returns:
            A new 2D list representing the current state of the board.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]