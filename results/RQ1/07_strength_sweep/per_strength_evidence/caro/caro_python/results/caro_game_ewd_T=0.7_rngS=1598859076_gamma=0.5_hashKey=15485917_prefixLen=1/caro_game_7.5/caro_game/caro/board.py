"""Board representation and operations for the Caro game.

This module provides the Board class which manages the state of the game board
and implements essential operations like cell access, bounds checking, and
detection of board fullness.
"""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for the Caro game.

    The board is a square grid initialized with empty cells represented as None.
    It supports bounds checking, setting/getting cell values, and detecting when
    the board is full.

    The board dimension defaults to 15x15 but can be customized during construction.

    Example usage:
        board = Board(size=15)  # 15x15 grid
        board.set_cell(7, 8, Player.X)
        occupant = board.get_cell(7, 8)  # returns Player.X
        is_full = board.is_full()  # returns bool
    """

    def __init__(self, size: int = 15) -> None:
        """Initializes a new Board with the specified size.

        The board starts as an empty grid filled with None values representing
        unoccupied cells.

        Args:
            size: The dimension of the square board (size x size). Must be >= 1.
        """
        self._size: int = size
        self._grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Checks if a position (row, col) lies within board boundaries.

        Valid positions satisfy: 0 <= row < self._size and 0 <= col < self._size.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            bool: True if row and col are valid indices for the grid; otherwise false.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieves the occupant of a specific board cell at (row, col).

        Assumes that (row, col) are valid indices; callers must ensure
        these indices are valid before invoking.

        Args:
            row: The row index of the cell (must be valid according to self.in_bounds()).
            col: The column index of the cell (must be valid according to self.in_bounds()).

        Returns:
            The Player occupying the cell (Player.X or Player.O), or None if empty.

        Raise:
            IndexError if row or col do not correspond to valid indices.
        """
        return self._grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Checks that a specific board cell at (row, col) is currently empty.

        Assumes that (row, col) are valid indices; callers must ensure
        these indices are valid before invoking.

        An "empty cell" means that self._grid[row][col] == None

        Args:
            row : The row index of the cell (must be valid according to self.in_bounds()).
            col : The column index of the cell (must be valid according to self.in_bounds()).

        Return:
            bool: True if cell contains no player (is None); False otherwise.

        Raise:
            IndexError if row or col do not correspond to valid indices.
        """
        return self._grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Assigns a specific player (Player.X or Player.O) to a board cell at (row, col).

        Assumes that (row, col) are valid indices; callers must ensure
        these indices are valid before invoking. Also ensures that the cell
        being set must already be empty.

        Modifies the internal state of the grid. After calling, the cell at
        (row, col) shall hold the given player.

        Args:
            row : The row index of the cell (must be valid according to self.in_bounds()).
            col : The column index of the cell (must be valid according to self.in_bounds()).
            player: The player (Player X or O) to place at this cell (must not be null).

         Raise:
            IndexError if row or col do not correspond to valid indices.
        """
        self._grid[row][col] = player

    def is_full(self) -> bool:
        """Checks that all cells in the grid are filled (occupied by players).

         No cell holds None in a fully occupied board:

        Return:
            bool: True if no cells are vacant (None) anywhere on the grid;
                   otherwise false.
        """
        for row in self._grid:
            if any(cell is None for cell in row):
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Returns an immutable deep copy of the underlying grid state.

         This method provides a safe view of the current board layout without direct
         modification access to the internal state.

         Return:
             List of rows of the grid (list[list[player or null]]) that reflects
              current board status.
        """
        return [row[:] for row in self._grid]