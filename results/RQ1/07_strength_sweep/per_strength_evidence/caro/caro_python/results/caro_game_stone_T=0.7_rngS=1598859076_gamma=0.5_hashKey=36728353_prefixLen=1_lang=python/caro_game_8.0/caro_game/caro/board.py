"""Board representation and operations for the Caro game.

This module implements the Board class which manages the 15x15 grid
and provides methods for checking cell occupancy, bounds, and full state.
"""

from typing import List, Optional, cast

from .types import Player


class Board:
    """Represents the game board for Caro.

    A square board of size x size, initialized with None values
    representing empty cells. Provides operations for cell manipulation
    and board state queries.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a board with the specified size.

        Args:
            size: The width and height of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")
        self.size = size
        # Initialize board with None values (empty cells)
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given row and column indices are within board limits.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if both indices are within valid bounds (0 to size-1),
            False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player currently at the specified board cell.

        Args:
            row: Row index (0-based) to query.
            col: Column index (0-based) to query.

        Returns:
            The Player occupying the specified cell, or None if the
            cell is empty.

        Raises:
            IndexError: If the row or col is not in bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds.")
        
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified board cell is empty.

        Args:
            row: Row index (0-based) to check.
            col: Column index (0-based) to check.

        Returns:
            True if the specified cell is None (empty),
            False if occupied by a Player.

        Raises:
            IndexError: If the row or col is not in bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds.")
            
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player marker at the specified board cell.

        Args:
            row: Row index (0-based) to place the player.
            col: Column index (0-based) to place the player.
            player: Player to place on board.

        Raises:
            IndexError: If the row or col is not in bounds.
            ValueError: If the specified board cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds.")
        
        if not self.is_empty(row, col):
            raise ValueError("Cannot place player in non-empty cell.")
        
        self.grid[row][col] = player
    
    def is_full(self) -> bool:
        """Check if all cells on this board are occupied.

        This is determined by counting the total number of None values
        in grid. When zero, all cells are taken, indicating a full board.

        Returns:
            True if all cells on board are non-None, False otherwise.
        """
        for row in self.grid:
            for cell in row:
                if cell is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create an independent copy (deep copy) of the internal grid.

        This allows external consumers (like game displays or serializations)
        to access the board content without risk of direct state mutations.

        Returns:
            A new 2-D list of the board grid with same structure and content.
        """
        return [row[:] for row in self.grid]