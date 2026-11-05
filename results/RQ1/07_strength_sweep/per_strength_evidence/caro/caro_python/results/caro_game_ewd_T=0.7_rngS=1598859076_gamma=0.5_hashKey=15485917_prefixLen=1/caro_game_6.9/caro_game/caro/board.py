"""Board representation and operations for the Caro game.

This module provides the Board class, which represents the game
grid and provides essential operations for managing stone placements,
checking bounds, and detecting when the board is full.
"""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of a specified size (default is 15x15),
    initialized with empty cells represented as None.
    """

    def __init__(self, size: int = 15) -> None:
        """Initializes a new Board instance with the specified size.

        Args:
            size: The dimension of the square board (size x size). Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size = size
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Checks if a position is within the board boundaries.

        Args:
            row: The zero-based row index to check.
            col: The zero-based column index to check.

        Returns:
            bool: True if the coordinates are valid for this board;
                False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieves the player at a specific board location.

        Assumes the coordinates are valid for this board (within boundaries).
        The caller is expected to ensure coordinates are valid before calling.

        Args:
            row: The zero-based row index of the cell.
            col: The zero-based column index of the cell.

        Returns:
            The player ('X' or 'O') occupying the cell,
            or None if the cell is empty.

        Raises:
            IndexError: If the coordinates provided are outside the board bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell position is out of bounds")
        
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Checks if a specific board cell is currently empty.

        Assumes the coordinates are valid for this board (within boundaries).
        The caller is expected to ensure coordinates are valid before calling.

        Args:
            row: The zero-based row index of the cell.
            col: The zero-based column index of the cell.

        Returns:
            bool: True if the cell at the specified position is None,
                  False otherwise.

        Raises:
            IndexError: If the coordinates provided are outside the board bounds.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Places a stone (player) on the specified position on the board.

        Assumes the coordinates and player are valid for this board
        (within boundaries and not already occupied). These checks
        are typically handled at a higher level (e.g. in the game engine).

        Args:
            row: The zero-based row index where the stone is to be placed.
            col: The zero-based column index where the stone is to be placed.
            player: The player ('X' or 'O') who places the stone at this cell.

        Raises:
            IndexError: If the coordinates provided are outside the board bounds.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Checks if the board has no remaining empty spaces.

        Iterates over all cells in the grid and returns False
        on the first encounter with an empty cell (None). True if
        every cell contains a stone (Player).

        Returns:
            bool: True if the grid is completely filled;
                False otherwise.
        """
        for row in self.grid:
            if any(cell is None for cell in row):
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Returns an immutable deep copy of the internal board representation.

        Provides read access to the current board layout without allowing
        external modifications of the internal state.

        Returns:
            A deep copy of the internal board layout as
              a two-dimensional list of Players or Nones.
        """
        return [row[:] for row in self.grid]