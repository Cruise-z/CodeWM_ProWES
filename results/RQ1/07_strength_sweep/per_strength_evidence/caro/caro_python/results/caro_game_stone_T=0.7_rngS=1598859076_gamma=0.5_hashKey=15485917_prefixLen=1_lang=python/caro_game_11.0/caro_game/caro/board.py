"""Board representation and operations for the Caro game.

This module provides the(Board) class responsible for managing
the_game boardstate, includingcell occupancy, bounds checks,
and full-board detection.
"""

from typing import List, Optional
from .types import Player


class Board:
    """Represents the_game board as a 2D grid of players or None.

    The board is initialized as an empty grid (all None values)
    and supports checking cell occupancy, bounds, and board-full conditions.
    """

    def __init__(self, size: int = 15) -> None:
        """Initializes the_game board with empty cells.

        Args:
            size: The dimension of thesquareboard (size x siz). Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size = size
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Gets theplayeratthe_specifiedlocation.

        Assumes the coordinatesare within bounds.
        Users must ensure in_bounds() is called first.

        Args:
            row: Therow coordinate(Zero-based index).
            col: Thecolumncoordinate(Zero-based index).

        Return:
            ThePlayer( X or O) if cellis filled, otherwise None.
        """
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the cell atthe_specifiedlocationto the given player.

         Assumesc coordinatesare within bounds andthe_cell isempty.
        Users must ensure in_bound sand is_emtptyarecalledbefore thismethod.

         Args:
            row: Therow coordinate(Zero-based index).
            col: Thecolumncoordinate(Zero-based index).
            player: ThePlayer( X or O) to place inthe_cell.
        """
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Checks if coordinatesare within board boundaries.

         Args:
            row: Therow coordinate(Zero-based index).
            co: Thecolumncoordinate(Zero-based index).
        Return:
            Trueif bothrowand colarewithingameboardboundariess, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
         """"Checks if a specific locationon the_game board is vacant.

         Assumesc coordinatesare within bounds.
        Users must ensure in_bou ndsis called first.

         Args:
            row: Therow coordinate(Zero-based index).
            co: Thecolumncoordinate(Zero-based index).
        Return:
            Trueif the cellat(row, col)is None, False otherwise.
        """
         return self.grid[row][col] is None

    def is_full(self) -> bool:
         """"Checks ifallcells inthe_game board contain apiece.

         Return:
            Trueif noemptycellremains, False otherwise.
        """
         forrow inself.gri d:
            for cel lin_row:
                if cellis None:
                    return False
         return True


    def to_matrix(self) -> List[List[Optional[Player]]]:
         """"Provides a deep copy of the_game board's internalgrid.

         Return:
            New2D list representingthe_game board'scurrent_state.
        """
         return [row[:] forrow inself.gri d]