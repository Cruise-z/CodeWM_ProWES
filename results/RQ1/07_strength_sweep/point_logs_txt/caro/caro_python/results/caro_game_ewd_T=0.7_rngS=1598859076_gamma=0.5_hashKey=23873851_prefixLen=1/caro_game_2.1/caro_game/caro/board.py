"""Board representation and operations for the Caro game.

This module provides the Board class which represents the game board
and contains all the necessary methods for board operations such as
setting/getting cells, checking bounds, and determining if the board is full.
"""

from typing import List, Optional
from .types import Player


class Board:
    """Represents the game board for a Caro (Gomoku) game.

    The board is a square grid of a specified size (default 15x15) where
    players take turns placing stones. The board tracks cell occupancies
    and provides utility methods for game logic.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board (default is 15)

        Raises:
            ValueError: If size is less than 1
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size: int = size
        # Initialize grid with None values representing empty cells
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying a cell at the given position.

        Args:
            row: The row index
            col: The column index

        Returns:
            The player occupying the cell or None if empty

        Note:
            Caller must ensure that (row, col) is within bounds.
        """
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a cell to be occupied by a player.

        Args:
            row: The row index
            col: The column index
            player: The player to place on the cell

        Note:
            Caller must ensure that (row, col) is within bounds and empty.
        """
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a position is within the board boundaries.

        Args:
            row: The row index
            col: The column index

        Returns:
            True if the position is valid (within board dimensions), False otherwise
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell at the given position is empty.

        Args:
            row: The row index
            col: The column index

        Returns:
            True if the cell is empty (contains None), False otherwise

        Note:
            Caller must ensure that (row, col) is within bounds.
        """
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Check if the board has no empty cells remaining.

        Returns:
            True if all cells are occupied, False otherwise
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board's grid as a matrix.

        Returns:
            A new 2D list representing the current state of the board
        """
        # Create a deep copy of the grid
        matrix: List[List[Optional[Player]]] = []
        for row in self.grid:
            matrix.append(row[:])  # Shallow copy of each row
        return matrix