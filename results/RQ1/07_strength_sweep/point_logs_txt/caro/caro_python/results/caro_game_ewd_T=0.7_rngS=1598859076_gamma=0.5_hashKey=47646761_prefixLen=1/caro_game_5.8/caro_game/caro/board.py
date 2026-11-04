"""
Board representation and operations for the Caro game.

This module provides the Board class which encapsulates the game board logic
including grid management, cell operations, boundary checking, and game state
detection such as whether the board is full.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from .types import Player


class Board:
    """
    Represents the Caro game board.

    A square grid of fixed size (default is 15x15) where players place stones.
    Cells can be empty (None) or occupied by a Player (X or O).
    """

    def __init__(self, size: int = 15):
        """
        Initialize the board with a given size.

        Args:
            size: The dimension of the square board (defaults to 15)

        Raises:
            ValueError: If size is less than 1
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size = size
        # Create an empty grid with None values
        self.grid: List[List['Player | None']] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if the given coordinates are within the board boundaries.

        Args:
            row: The zero-based row index
            col: The zero-based column index

        Returns:
            True if both row and col are valid indices for the board,
            False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> 'Player | None':
        """
        Get the player occupying a specific cell on the board.

        Args:
            row: The zero-based row index
            col: The zero-based column index

        Returns:
            The Player (X or O) if the cell is occupied, None otherwise.
            Caller ensures coordinates are valid (in_bounds check should be done before).
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """
        Check whether the specified cell on the board is empty.

        Args:
            row: The zero-based row index
            col: The zero-based column index

        Returns:
            True if the cell is empty (None), False if occupied.

        Note:
            Caller ensures coordinates are valid (in_bounds check should be done before).
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """
        Place a player's stone on the specified cell.

        Args:
            row: The zero-based row index
            col: The zero-based column index
            player: The player (X or O) placing the stone

        Note:
            Caller ensures coordinates are valid (in_bounds check should be done before)
            and that cell is empty (is_empty check should be done before).
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """
        Check whether all cells on the board have been occupied.

        Returns:
            True if none of the cells contain None, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List['Player | None']]:
        """
        Return a deep copy of the board's grid as a 2D list.

        This provides external code a snapshot of the board's current state.
        Changes made to the returned matrix do not affect the internal grid.

        Returns:
            A new 2D list containing copies of the board's cell data.
        """
        # Create a shallow copy of rows, then create copies of the contents
        return [row[:] for row in self.grid]