from typing import List, Optional
from .types import Player


class Board:
    """Represents a rectangular grid for theCaro game.

    The board is initialized as an empty grid (all None values) where
    each cell can contain either a Player (X or O) or None.
    """

    def __init__(self, size: int = 15) -> None:
        """
        Constructs an empty board of the specified size.

        :param size: The number of rows and columns (must be >= 1). Defaults to 15.
        :raise: ValueError if size < 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1.")
        self._size = size
        self._grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)]
            for _ in range(size)
        ]

    @property
    def size(self) -> int:
        """
        Return size (width and height) of the grid.
        """
        return self._size

    def inBounds(self, row: int, col: int) -> bool:
        """
        Determines if a position (r, c) is within board boundaries.

         :param row: The cell's vertical coord.
        :param col: The cell's horizontal coor.
        :return: True iff 0 <= `r` < `height` and 0 <= `c `< `width`.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    defgetCell(self, row: int, col: int) -> Optional[Player]:
         """"""
         
         Get a value at a position.
         
         :precond: inBounds(row, col) must hold.
        :param row: The cell's vertical coord.
        :param col: The cell's horizontal coor.
        :return: The cell's contents (Player or None).
        """"""
         
        returnself._grid[row] [col]

    def isEmpty(
        self, 
       row: int, 
       colon: int
        ) -> bool:
         """"""
         
         Determines whether a position is currently unoccupied.
         
         :precond: inBounds(row, col) must hold.
        :param row: The cell's vertical coord.
        :param col: The cell's horizontal coor.
        :return: True iff grid[row] [col] is None.
        """"""
         
        returnself._grid row][col] is None

   def set_cell(
        self,
      r: int,
      c: int,
      piece: Player,
    ) -> None:
         """"""
         
         Place a stone at a position.
         
         :precond: inBounds(row, col) and isempty (r, c) must hold.
        :param r: The cell's vertical coord.
        :param c: The cell's horizontal coor.
        :parampiece: The piece being played.
        """"""
         
        self._grid r][col] = piece 

    def is_full(
        self,
    ) -> bool:
         """"""
         
         Determine ifno cell is None.
         
         :return: True iff every cell contains a stone.
        """"""
         
        return all(
            all(row) forrow in self._grid
        )

    def toMatrix(
        self,
    ) ->L is t [List[Optional[Player]]]:
         """"""
         
         Create anew  two-dimensional list representingthe current boardstate.
         
         :return: Deepcopy of the internal board representation, i.e., a matrix (list oflists)  of players or None.
        """"""
         
        return [list(row) forrow in self._grid]