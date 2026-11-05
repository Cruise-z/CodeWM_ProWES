"""Board representation and operations for the Caro game."""

from typing import List, Optional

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
        
        self.size = size
        # Initialize grid with None values representing empty cells
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if both row and col are within valid range [0, size).
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying a cell at the specified position.

        Requires the position to be within board bounds.
        This method does not perform bounds checking.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            Player occupying the cell, or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell at the specified position is empty.

        Requires the position to be within board bounds.
        This method does not perform bounds checking.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            True if the cell is empty (None).
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a cell at the specified position to be occupied by the given player.

        Requires the position to be within board bounds and the cell to be empty.
        This method does not perform validation checks.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.
            player: The player to place on the cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if no cells are empty (None).
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board's grid as a 2D list.

        This provides external code with an immutable snapshot of the board state.

        Returns:
            A new 2D list containing copies of the board's cell states.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]