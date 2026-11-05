"""Board representation and operations for the Caro game.

This module provides the Board class which handles the 15x15 grid structure
and all related operations such as cell access, bounds checking, and emptiness checks.
"""

from typing import List, Optional, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player

class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of configurable size (default 15x15) where each cell
    can either be empty (None) or occupied by a player (X or O).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The size of the square board (must be >= 1).

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size: int = size
        self.grid: List[List[Optional['Player']]] = [
            [None] * size for _ in range(size)
        ]

    def get_cell(self, row: int, col: int) -> Optional['Player']:
        """Get the player occupying a cell.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            The player occupying the cell or None if empty.

        Precondition: Cell must be within bounds (checked by caller).
        """
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """Set a cell to be occupied by a player.

        Args:
            row: The row index.
            col: The column index.
            player: The player to place on the cell.

        Precondition: Cell must be within bounds and empty (checked by caller).
        """
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a position is within the board boundaries.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the position is within the board, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell is empty.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the cell is empty (None), False otherwise.

        Precondition: Cell must be within bounds (checked by caller).
        """
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Check if the board has no empty cells remaining.

        Returns:
            True if the board is completely filled, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional['Player']]]:
        """Get a deep copy of the board's grid as a matrix.

        Returns:
            A new 2D list representing the current state of the board.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]