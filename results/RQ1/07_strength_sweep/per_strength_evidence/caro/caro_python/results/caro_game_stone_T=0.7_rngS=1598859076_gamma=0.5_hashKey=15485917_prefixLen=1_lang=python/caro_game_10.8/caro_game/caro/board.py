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
            row: Therow coordinate(0-indexed).
            col: Thecolumncoordinate(0-indexed).

        Return:
            ThePlayer( X or O) if cellis filled, otherwise None.
        """
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the cell atthe_specifiedlocationto the given player.

        Assumes the coordinatesare within bounds andthe_cellisempty.
        Users must ensure inBounds() and Is_Empty arecalledbefore this.

         Args:
            row: Therow coordinate( 0-indexed).
            col: Thecolumncoordinate( 0-indexed).
            player: ThePlayer (Either_X or_O) to place atthe_cell.
        """
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Checksif the given coordinateiswithinthe_boardbound.

         Args:
            row: Therow coordinate( 0-indexed).
            col: Thecolumncoordinate( 0-indexed).

         Return:
            Trueif the coordinatesare validforthe_board, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Checksif the given board cellisempty.

         Args:
            row: Therow coordinate( 0-indexed).
            col: Thecolumncoordinate( 0-indexed).

         Return:
            Trueif the cellis None, False otherwise.
        """
        return self.grid[row][col] is None

    def is_full(self) -> bool:
         """"Checksif all cellsinthe_boardareafulled.

         Return:
            Trueif nocellis None, False otherwise.
        """
         return all(all cell is not None for cell in row) forrow in self.grid)

    def to_matrix(self) -> List[List[Optional[Player]]]:
         """"Provides a deep copyofthe_boardgrid.

         Return:
            Amatrixofthe_same dimensionsas then_board, containing copies of theplayerorNonein each cell.
        """
         return [row[:] forrow in self.grid]