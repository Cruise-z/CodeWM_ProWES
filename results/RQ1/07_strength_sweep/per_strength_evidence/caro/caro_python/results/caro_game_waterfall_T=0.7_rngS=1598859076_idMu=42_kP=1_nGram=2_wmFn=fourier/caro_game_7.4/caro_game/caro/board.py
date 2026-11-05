"""Board representation and operations for Caro game."""

from typing import List, final

from .types import Player


@final
class Board:
    """Represents the game board for Caro.

    The board is a 2D grid of players or None values, where None indicates an
    empty cell. The board supports operations like getting, setting, and checking
    cell occupancy, checking if a position is within the bounds of the board, and
    determining if the board is full.

    Attributes:
        _grid (List[List[Player | None]]): Internal representation of the board grid.
        _size (int): Dimension of the square board.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new board instance with specified size (default 15x15).

        Args:
            size (int): Dimension of the square board, must be >= 1. Defaults to 15.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")

        self._size: int = size
        self._grid: List[List[Player | None]] = [[None] * size for _ in range(size)]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given row and column coordinates are valid indices.

        Args:
            row (int): Row index to check.
            col (int): Column index to check.

        Returns:
            bool: True if the position is within the bounds [0, self._size),
            otherwise, False.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def get_cell(self, row: int, col: int) -> Player | None:
        """Get player occupying the specified cell if in bounds.

        Args:
            row (int): Row index of the desired cell.
            col (int): Column index of the desired cell.

        Returns:
            Player or None: Player at the specified cell if in bounds;
            otherwise, raises IndexError.

        Raises:
            IndexError: if the given row and col are out of bounds
                of the current grid.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Position ({row},{col}) is out of bounds.")
        
        return self._grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell on the board contains no stone ('None').

        Args:
            row (int): Row index of the desired cell.
            col (int): Column index of the desired cell.

        Returns:
            bool: True if the position has a 'None', false if the position
            contains another Player. Will raise an exception if the position
            exceeds bounds.

         Raises:
            IndexError: if the given row and col are out of bounds
                of the current grid.
        """    
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a cell on the board to a particular stone value.

         This method should be validated for in bounds and emptiness
         externally (before calling this method).

        Args:
            row (int): Row index of the desired tile
            col (int): Column index of the desired tile
            player (Player): Value to set the position. Cannot be ``player``
                itself; the caller ensures this invariant is checked elsewhere
                in Caro game.

         Raises:
            KeyError: if the given row and col are out of bounds
                of the current grid.
        """    
        if self.get_cell(row, col) is not None:
            raise AssertionError("Can not set an occupied position on the Board")

        if self.is_empty(row, col):
            self._grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the current grid is filled entirely with stones.

         The method iteratively examines each cell using ``is_empty`` to check if there remains an
         'unfilled cell'; if there exist even one such, returnFalse. If all have a 'value'
          then return True.

         Returns:
            bool: true iff every element in board grid is occupied (not None)
        """    
        for i_row in range(self._size): 
            for i_col in range(self._size): 
                if self.is_empty(i_row, i_col):
                    return False
        
        return True 

    def to_matrix(self) -> List[List[Player | None]]:
        """Return the current game board grid for external usage.

         This method returns the internal board grid by creating deep copy
         (list of rows).

         Note: The resulting list is separate from the internal board's storage,
         but the elements themselves are reference copies from the Board grid for
         performance reasons and are assumed to be unmodifiable once returned.

         Returns :
             The board grid (list of rows)
        """    
        return [row[:] for row in self._grid]