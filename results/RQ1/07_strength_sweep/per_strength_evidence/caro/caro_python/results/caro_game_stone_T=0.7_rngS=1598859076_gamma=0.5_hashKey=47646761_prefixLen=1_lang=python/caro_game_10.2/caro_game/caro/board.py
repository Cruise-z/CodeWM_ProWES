"""
Board representation and operations for the CaroGame.

This module provides the Board class which encapsulates a square grid
of players or None, implementing bounds checking, cell manipulation,
and full-board detection. It is part of the publicAPI and is exported
by caro/__init__.py. It must not import from engine or entrypoint modules.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from .types import Player


class Board:
    """
    A square grid representation for a CaroGame.

    This class stores a 2D list (matrix) representing a game board.
    Each cell can have a Player (either 'X' or 'O') or None.
    """

    def __init__(self, size: int = 15) -> None:
        """
        Initialize a square board of given size.

        Args:
            size (int): Dimensions of the board (defaults to 15 for a standard game).

        Raises:
            ValueError: if size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")
        
        self.size = size
        # Create an empty grid of the specified size
        self.grid: List[List['Player | None']] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if row and col correspond to an valid position within the board.

        Args:
            row (int): Row index.
            col (int): Column index.

        Returns:
            bool: True if both row and col satisfy  0 <= index < size, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> 'Player | None':
        """
        Return the player at the specified position or None if unoccupied.

        Args:
            row (int): Row index.
            col (int): Column index.

        Returns:
            Player | None: The player at (row, col) or None if not occupied.

        Note:
           Pre condition: Must be bounds checked via in_bounds() first.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """
        Check if specified position is free (None) .

         Args:
             row (int): Row index.
             col (int): Column index.

        Returns:
             bool: True if position is None, False if already occupied.

        Note:
           Pre condition: Must be bounds checked via in_bounds() first.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """
         Set the specified position to occupy by the player.

        Args:
             row (int): Row index.
             col (int): Column index.
             player (Player) :The Player to place at (row, col).

         Note:
             Pre conditions:
             - Must be bounds checked via in_bounds().
              - Must be empty as checked by is_empty().
              - These assertions should be made by the caller (like a Game Engine).
         """
        self.grid[row][col] = player
        
    def is_full(self) -> bool:
        """
         Check if board has no cells left to play.

        Return:
             bool: True if board is completely full, False if any cell is None.
        """
        for row in range(self.size):
           for col in range(self.size):
               if self.grid[row][col] is None:
                  return False
        return True

    def to_matrix(self) -> List[List['Player | None']]:
       """"
         Produce a shallow deep-copy of the internal grid representation.

        Return:
             A new list[list[Player|None]], with the same values as the internal grid.
        """
       # Create new list to avoid direct mutation issues
       return [ row[:] for row in self.grid]