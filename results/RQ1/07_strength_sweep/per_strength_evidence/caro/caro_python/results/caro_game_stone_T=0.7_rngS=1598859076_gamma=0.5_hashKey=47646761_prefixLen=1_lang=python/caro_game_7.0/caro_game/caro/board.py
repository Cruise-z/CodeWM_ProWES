"""
Board representation and operations for the Caro game.

This module provides the Board class which encapsulates a square grid
of players and supports basic board operations like setting and getting
cell values, checking bounds, and determining if the board is full.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from .types import Player


class Board:
    """
    Represents the game board for a Caro match.

    A square grid of fixed size (default 15x15) where each cell can be
    None (empty) or hold a Player value ('X' or 'O').
    """

    def __init__(self, size: int = 15) -> None:
        """
        Initialize a new Board with specified size.

        Args:
            size: The dimension of the square board (defaults to 15).

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size = size
        # Initialize grid with None for all positions
        self.grid: List[List['Player | None']] = [[None for _ in range(size)] for _ in range(size)]

    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if row and col indices are within the board's boundaries.

        Args:
            row: The zero-based row index.
            col: The zero-based column index.

        Returns:
            True if both row and col are valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> 'Player | None':
        """
        Get the player occupying a specific position.

        Requires: (row, col) must be in bounds.

        Args:
            row: The zero-based row index.
            col: The zero-based column index.

        Returns:
            Player if occupied, None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """
        Check if a specific position is unoccupied.

        Requires: (row, col) must be in bounds.

        Args:
            row: The zero-based row index.
            col: The zero-based column index.

        Returns:
            True if position is empty (None), False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """
        Assign a player to a specific position.

        Requires: (row, col) must be in bounds and the cell must be empty.

        Args:
            row: The zero-based row index.
            col: The zero-based column index.
            player: The player to place at the specified position.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """
        Check if all positions on the board have been occupied.

        Returns:
            True if board is completely full, False if any cell is still None.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List['Player | None']]:
        """
        Return a deepcopy of the internal grid representation.

        This allows external code to inspect board state without
        accidentally modifying the internal game board.

        Returns:
            A new 2D list containing copies of the board's contents.
        """
        # Create a shallow copy of rows
        result = [list(row) for row in self.grid]
        return result