"""Board representation and operations for the Caro game.

This module implements the Board class which manages the game grid,
providing methods for cell access, bounds checking, and board state
detection including full-board checks.
"""

from typing import List, Optional, cast

from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is initialized as a grid of size x size with all cells
    initially set to None, indicating empty positions. The grid stores
    Player values for occupied positions or None for empty positions.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new Board with the specified size.

        Args:
            size: The size of the square board (default is 15).
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size = size
        # Initialize board with None values
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given row and column coordinates are within board limits.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if both indices are within valid bounds, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player currently at the specified board position.

        This method requires that the provided indices are within valid bounds.
        Calling code must ensure bounds checking via `in_bounds` before
        invoking `get_cell`.

        Args:
            row: The row coordinate of the desired cell.
            col: The column coordinate of the desired cell.

        Returns:
            The Player occupying the specified cell, or None if the cell is empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Determine whether a specified board cell is currently vacant.

        This function checks both the bounds and content of the specified cell.
        Bounds checking is expected prior to calling this function.

        Args:
            row: The row coordinate of the checked position.
            col: The column coordinate of the checked position.

        Returns:
            True if the specified board cell is None (empty), False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place the specified player's stone at the indicated position.

        This function modifies the internal state of the board and assumes
        prior bounds and validity verification (like empty check) is performed
        by the caller (typically the CaroGame engine).

        Args:
            row: The target row coordinate.
            col: The target column coordinate.
            player: The player placing their marker at the position.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        This function scans through every element in the grid. If any cell
        holds a None (meaning it's empty), immediately returns False.
        Otherwise, returns True if all cells are non-None.

        Returns:
            True if the board is completely filled, False otherwise.
        """
        for row in self.grid:
            for cell in row:
                if cell is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Provide a deep copy view of the board grid.

        This allows external components to access the board content without
        being able to mutate internal state directly.

        Returns:
            A new list of lists containing players or None, representing
                the current state of the board.
        """
        return [row[:] for row in self.grid]