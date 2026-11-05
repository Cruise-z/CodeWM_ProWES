"""
Board representation and operations for the Caro game.

This module provides the Board class, which manages the game state
as a grid of cells, each containing either a Player or None.
"""

from typing import List, Optional, Tuple

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of specified size, defaulting to 15x15.
    Each cell can contain a Player (X or O) or None, indicating an empty space.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the given size.

        Args:
            size: The size of the square board. Must be >= 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size = size
        # Initialize the grid with None values
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if the coordinates are within bounds, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at the specified position.

        This method assumes the position is valid (within bounds).
        If the position is out of bounds, behavior is undefined.

        Args:
            row: The row coordinate.
            col: The column coordinate.

        Returns:
            The player at the position, or None if the cell is empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the cell at the given coordinates is empty.

        This method assumes the position is valid (within bounds).
        If the position is out of bounds, behavior is undefined.

        Args:
            row: The row coordinate.
            col: The column coordinate.

        Returns:
            True if the cell is empty, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the cell at the given coordinates to contain the given player.

        This method assumes the position is valid and the cell is currently empty.
        If these assumptions are not met, behavior is undefined.

        Args:
            row: The row coordinate.
            col: The column coordinate.
            player: The player to set in the cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with players.

        Returns:
            True if all cells contain a player, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board's grid.

        This provides a snapshot of the board state suitable for external viewing
        without exposing direct access to the internal mutable grid.

        Returns:
            A new 2D list representing the board grid.
        """
        # Create a deep copy of the grid
        return [row.copy() for row in self.grid]