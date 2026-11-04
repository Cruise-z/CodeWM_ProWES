"""Board representation and operations for the Caro game."""

from typing import List, Optional, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player


class Board:
    """Represents the game board as a square grid."""

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The size of the square board (default is 15).
        
        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size: int = size
        # Initialize grid with None values
        self.grid: List[List[Optional['Player']]] = [
            [None] * self.size for _ in range(self.size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given position is within the board boundaries.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the position is valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional['Player']:
        """Get the player occupying the specified cell.

        Requires that the position is within bounds.
        This method doesn't check bounds.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            The Player who occupies this cell or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Determine if the specified cell is unoccupied.

        Requires that the position is within bounds.
        This method doesn't check bounds.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the cell is empty, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """Set the player in the specified cell.

        Requires that the position is within bounds and the cell is empty.
        This method doesn't check bounds or emptiness.

        Args:
            row: The row index.
            col: The column index.
            player: The Player who occupies this cell now.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Determine if the entire board is filled.

        Returns:
            True if no cell is None, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional['Player']]]:
        """Provide a deep copy of the grid as a matrix.

        Returns:
            A new 2D list with copies of all elements.
        """
        # Perform a deep copy of the grid
        return [row[:] for row in self.grid]