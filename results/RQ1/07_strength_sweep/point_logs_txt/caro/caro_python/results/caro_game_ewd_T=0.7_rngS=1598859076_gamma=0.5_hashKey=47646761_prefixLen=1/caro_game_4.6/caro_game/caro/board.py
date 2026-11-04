"""Board representation and operations for the Caro game."""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of configurable size (default 15x15).
    Each cell can be empty (None) or occupied by a Player (X or O).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the specified size.

        Args:
            size: The dimension of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size: int = size
        self.grid: List[List['Player | None']] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The zero-based row index.
            col: The zero-based column index.

        Returns:
            True if both row and col are valid indices for the board.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> 'Player | None':
        """Get the player occupying a specific cell, if any.

        Requires that (row, col) are valid board coordinates.

        Args:
            row: The zero-based row index.
            col: The zero-based column index.

        Returns:
            The player occupying the cell, or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a specific cell is empty.

        Requires that (row, col) are valid board coordinates.

        Args:
            row: The zero-based row index.
            col: The zero-based column index.

        Returns:
            True if the cell is empty (None).
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """Set a player to occupy a specific cell.

        Requires that (row, col) are valid board coordinates and the cell is empty.

        Args:
            row: The zero-based row index.
            col: The zero-based column index.
            player: The player to place on the board.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Determine whether all cells on the board have been occupied.

        Returns:
            True if no cells are empty (None).
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List['Player | None']]:
        """Create a deep copy of the board's current state.

        Returns:
            A new 2D list representing the board's state.
        """
        return [row[:] for row in self.grid]