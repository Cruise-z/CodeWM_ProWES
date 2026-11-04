"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of the specified size, initially filled with None values
    representing empty cells. Players can occupy cells with their stones.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the specified size.

        Args:
            size: The dimension of the square board (default is 15).

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size: int = size
        self.grid: List[List[Optional[Player]]] = [[None for _ in range(size)] for _ in range(size)]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both row and col are within valid bounds (0 <= row < size and 0 <= col < size).
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying a specific cell.

        Requires that the cell coordinates are valid (in bounds). This method does not perform
        bounds checking for performance reasons; callers should ensure that in_bounds() returns True
        before calling this method.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player occupying the cell, or None if the cell is empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a specific cell is empty.

        Requires that the cell coordinates are valid (in bounds). This method does not perform
        bounds checking for performance reasons; callers should ensure that in_bounds() returns True
        before calling this method.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty (contains None), False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a player to occupy a specific cell.

        Requires that the cell coordinates are valid (in bounds) and the cell is empty.
        This method does not perform validation; callers should ensure that in_bounds()
        and is_empty() return True before calling this method.

        Args:
            row: The row index of the cell to set.
            col: The column index of the cell to set.
            player: The player to place on the cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board has no empty cells left.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board's grid as a matrix.

        This provides a snapshot of the current state that can be safely shared
        with external components without risking accidental mutation.

        Returns:
            A new 2D list containing copies of the board's state.
        """
        return [row[:] for row in self.grid]