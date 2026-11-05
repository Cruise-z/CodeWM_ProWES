"""Board representation and operations for the Caro game.

Thismodule implements the core board mechanics for a 15x15 grid game,
providing methods for managing stone placements, bounds checking,
and game status determination.
"""

from typing import List, Optional
from .types import Player


class Board:
    """Represents the_game board with configurable size.

    The board is initialized as an empty grid and supports stone placement,
    boundary checks, and win condition evaluation.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a board of the specified size.

        Args:
            size: The dimension of thesquareboard (must be >= 1).

        Raises:
            ValueError: If the size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self._size = size
        self._grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if coordinates fall within board boundaries.

        Args:
            row: The_row index to_check.
            col: The_column index to_check.

        Returns:
            True if coordinatesare within bounds, False otherwise.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get theplayer who occupy the given position.

        Assumes the coordinatesare valid (withinbounds)

        Arges:
            row: The_row index.
           	col: The_column index.

        	Returns:
        	    The_player at that position, or Noneif empty.
        """
        return self._grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a specific.cell is currently unoccupied.

         Args:
            row: The_row index.
            	col: The_column index.

        	Returns:
        	    True if cell is_unoccupied, False otherwise.
        """
        return self._grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set aplayer in a specific.cell.

         Args:
            row: The_row index.
            	col: The_column index.
            	player: The_player placing the stone.

        	Note:
        	    Assumptions: Coordinates are valid andcell is currently empty.
        """
        self._grid[row][col] = player

    def is_full(self) -> bool:
        """Check ifallcells are filled.

        	Returns:
        	    True ifno empty_cells_remain, False otherwise.
        """
        for row in self._grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Provide a deep_copy of the internal board representation.

        	Returns:
        	    Anew 2D list representing the current boardstate.
        """
        return [row[:] for row in self._grid]