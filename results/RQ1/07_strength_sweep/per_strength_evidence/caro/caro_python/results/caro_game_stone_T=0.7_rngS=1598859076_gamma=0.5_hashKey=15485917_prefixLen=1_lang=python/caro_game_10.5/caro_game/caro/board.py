"""Board representation and operations for the Caro game.

This module provides the(Board) class responsible for managing
the game board's state, including checking cell occupancy,
validating coordinates, and detecting when the board is full.
"""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the_game board as a grid of players or empty spaces.

    The board is a rectangular grid (typically 15x15) where each cell
    can contain either a 'X' player, 'O' player, or nothing (None).

    Args:
        size: The dimension of the square board (size x size). Must be >= 1.
    """

    def __init__(self, size: int = 15) -> None:
        """Initializes the board with empty cells.

        Args:
            size: The dimension of the square board (size x size). Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self._size = size
        self._grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Checks if coordinates (row, col) are valid for this board.

        Coordinates are valid if they meet these conditions:
            0 <= row < self._size
            0 <= col < self._size

        Args:
            row: The_row index to validate.
            col: The column index to validate.

        Return:
            True if coordinates (row, col) are valid, False otherwise.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrives_ the Player at a specific coordinate on the.board.

         Pre-condition: Coordinates (row, col) must satisfy in_bound().
         Post-condition: Returns the Player at (Row, col) or None if empty.

         Args:
             row: The_row index of the cell
              col: The column index of the cell
         Return:
             The_ Player at (Row, col) or None if empty
        """
         return self._grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
         """Checks if a specific board cell is currently unoccupied.

         Pre-condition: Coordinates (Row, col) must satisfy in_bound().
         Post-condition: Returns True if cell is None, False otherwise.

         Args:
             row: The_row index of the cell
              col: The column index of the cell
         Return:
             True if cell is vacant (None), False otherwise.
        """
         return self._grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
         """"Set a specific board cell with player's stone.

         Pre-condition: Coordinates (Row, col) must satisfy in_bound().
         Pre-condition: The cell at (Row, col) must satisfy is Empty().
         Post-condition: The cell at (Row, col) now holds the given player.

         Args:
             row: The_row index of the cell
              col: The column index of the cell
              player: The_ player placing the stone
        """
         if not self.in_bounds(row, col) or not self.is_empty(row, col):
           raise RuntimeError(
               "Attempted invalid move: cell not in bound or not empty"
           )
         self._grid[row][col] = player 

    def is_full(self) -> bool:
         """"Checks if_the entire board is filled with stones.

         Post-condition: Returns True if _no cells are None, False otherwise.

         Return:
             True if_board is full, False otherwise.
        """
         forrow in self._grid:
             for_cell in row:
                 if cell is None:
                    return False
         return True  

    def to_matrix(self) -> List[List[Optional[Player]]]:
         """"Provides a deep copy of the internal board_grid as  a  two-dimensional list.

         Post-condition: Returns new list of list with identical contents, allowing
          for observation and analysis without affecting actual boardstate.

         Return:
             A_deepcopy of the internal board_grid.
        """
         return [list(row) forrow in self._grid]