"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of a specified size (default 15x15) where
    each cell can contain a Player's stone (X or O) or be empty (None).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new board with the given size.

        Args:
            size: The size of the square board (must be >= 1).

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
        """Get the player at the specified position on the board.

        Assumes the coordinates are valid (within bounds). Callers should ensure
        in_bounds() returns True before calling this method.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            The Player occupying the cell (X or O), or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell at the specified position is empty.

        Assumes the coordinates are valid (within bounds). Callers should ensure
        in_bounds() returns True before calling this method.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the cell contains None, indicating it's empty.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the cell at the specified position to the given player.

        Assumes the coordinates are valid and the cell is currently empty.
        Callers should ensure these conditions are met before calling this method.

        Args:
            row: The row index.
            col: The column index.
            player: The player (X or O) to place on the cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are filled.

        Returns:
            True if no cells are empty (None), False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the internal board representation.

        Returns:
            A new list of lists containing copies of the board state.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]