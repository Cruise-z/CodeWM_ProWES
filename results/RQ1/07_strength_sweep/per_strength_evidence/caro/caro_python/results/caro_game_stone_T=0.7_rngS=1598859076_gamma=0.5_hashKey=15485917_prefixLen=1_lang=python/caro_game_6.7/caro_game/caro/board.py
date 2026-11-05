"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for the Caro game.

    The board is a square grid of a specified size (default 15x15) where
    each cell can contain either a Player (X or O) or None (empty).
    
    The board is initialized with all cells set to None, indicating empty spaces.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new board with the given size.

        Args:
            size: The size of the square board. Must be at least 1.
            
        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size = size
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a position (row, col) is within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both row and col are within bounds (0 <= row < size, 0 <= col < size),
            False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at a specific cell (row, col).

        Assumes the cell is within bounds. Callers are responsible for
        ensuring this condition is met.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player at that cell (Player.X, Player.O) or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a specific cell (row, col) is empty.

        Assumes the cell is within bounds. Callers are responsible for
        ensuring this condition is met.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is None (empty), False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a specific cell (row, col) to a player.

        Assumes the cell is within bounds and currently empty.
        Callers are responsible for enforcing these conditions.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player (Player.X or Player.O) to place at that cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with stones.

        Returns:
            True if no cells are empty (None), False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Return a deep copy of the internal board representation.

        Useful for observers that need a stable snapshot of the current board
        without modifying the underlying structure.

        Returns:
            A nested list representing the current board state.
        """
        return [row[:] for row in self.grid]