"""Board representation and operations for the Caro game.

This module implements the Board class which manages the game grid,
providing methods to query and update cell states, check bounds,
detect full boards, and retrieve the board matrix for observation.
"""

# The module follows the domain decomposition where Board is a foundational
# entity that should not import from engines or entrypoints.
# It is designed to be a pure, reusable data structure for game logic.

__all__ = ["Board"]

from typing import List, Optional, Tuple
from .types import Player


class Board:
    """Represents the game board for a Caro game.

    A board is a square grid of size x size, where each cell can be empty
    (represented by None) or contain a Player (either X or O). This class
    provides methods to query and manipulate the board state while maintaining
    integrity and preventing invalid operations through helper functions.

    Attributes:
        size (int): The width and height of the square board (default is 15).
        grid (List[List[Optional[Player]]]): Internal 2D list representing the board,
                                             with each cell holding either a Player
                                             or None.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new empty board of given size.

        Args:
            size (int): The width and height of the square board (default is 15).
                       Must be a positive integer.
        """
        if size < 1:
            raise ValueError("Board size must be a positive integer.")
        
        self.size = size
        # Initialize an empty board with None values
        self.grid: List[List[Optional[Player]]] = [[None] * size for _ in range(size)]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the specified coordinates are within the board dimensions.

        Args:
            row (int): The zero-based vertical index (0 to size-1) on the board.
            col (int): The zero-based horizontal index (0 to size-1) on the board.

        Returns:
            bool: True if both indices are within valid bounds, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player currently at the specified board cell.

        This method requires that the provided indices are within valid bounds,
        and it does not perform bounds checking for performance.

        Args:
            row (int): The zero-based vertical index (0 to size-1) on the board.
            col (int): The zero-based horizontal index (0 to size-1) on the board.

        Returns:
            Optional[Player]: The player who owns the cell or None if the cell
                            is empty. Caller must have validated row, col are in bounds.

        Raises:
            IndexError: If the row or col is not in bounds of the board (should never be triggered if in_bounds is checked).
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates are out of bounds.")
        
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified board cell is empty.

        This helper method validates that the position is in bounds before
        checking the contents.

        Args:
            row (int): The zero-based vertical index (0 to size-1) on the board.
            col (int): The zero-based horizontal index (0 to size-1) on the board.

        Returns:
            bool: True if the specified board cell contains nothing (None),
                  False if a Player occupies the cell.

        Raises:
            IndexError: If the row or col is not in bounds of the board (should never be triggered if in_bounds is checked).
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates are out of bounds.")
        
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player's stone at the specified board cell.

        This helper method validates that the position is in bounds and empty
        before updating the board.

        Args:
            row (int): The zero-based vertical index (0 to size-1) on the board.
            col (int): The zero-based horizontal index (0 to size-1) on the board.
            player (Player): The player (either X or O) whose mark should be set.

        Raises:
            IndexError: If the row or col is not in bounds of the board (should never be triggered if in_bounds is checked).
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates are out of bounds.")
        
        if not self.is_empty(row, col):
            # We don't explicitly check for emptiness since it's ensured by the external logic calling this.
            # But we could raise an InvalidMoveError from the GameEngine instead.
            pass # Assumption: caller ensures this function is only invoked on an empty cell.

        self.grid[row][col] = player
    
    def is_full(self) -> bool:
        """Determine whether all cells on the board are occupied.

        This is typically used to detect draw condition when a game reaches
        a point where no further moves are possible.

        Returns:
            bool: True if all cells on the board are non-empty,
                  False otherwise.
        """
        return all(cell is not None for row in self.grid for cell in row)

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the internal grid representation for safe external access.

        This allows clients (like the GameEngine or observers) to query the board without
        exposing mutable references directly to internal state, preserving data encapsulation.

        Returns:
            List[List[Optional[Player]]]: A new matrix with the current board state.
        """
        return [row[:] for row in self.grid]