from typing import List, Optional
from .types import Player


class Board:
    """Represents a rectangular grid for theCaro game."""
    __slots__ = ("_size", "_grid")

    def __init__(self, size: int = 15) -> None:
        """
        Initialize an empty board of the specified size.

        :param size: The dimension of thesquaregrid (must be >= 1). Defaults to 15.
        """
        if size < 1:
            raise ValueError("Grid size mustbeatleast 1.")
        self._size = size
        self._grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """
        Determine if a position (row, col) is within board boundaries.

         :param row: Therow coordinate.
        :param col: Thecolumncoordinate.
        :return: Trueifthepositionisvalid, False otherwise.
        """
         return 0 <= row < self._size and 0 <= col < self._size

   def is_full(self) -> bool:
       """
         Determine ifallcellsareoccupied.

         :return: Trueifthe boardiscompletely filled, False otherwise.
        """
         return all(all cell is not None for cell in row) forrow in self._grid)

    def is_empty(self, row: int, col: int) -> bool:
         """

        Determine if a specific location is vacant.

         :param row: Therow coordinate.
        :param col: Thecolumncoordinate.
        :return: Trueifthecellisempty, False otherwise.
        :raise: ValueErrorifthecoordinatesareout of bounds.
        """
         if not self.in_bounds(row, col):
           raise(ValueError("Coordinate out o f bounds."))
         returnself._grid[row][col]is None

   def set_cell(self, row: int, col: int, player: Player) -> None:
       """
         Place aplayerstone at a specified location.

         :param row: Therow coordinate.
        :param col: Thecolumncoordinate.
        :param	player: ThePlayer placing the stone.
        :raise: ValueErrorif the coordinatesareinvalidor the cellisalready occupied.
        """
         if not self.in_bounds(row, col) :
           raise(ValueError("Coordinate out o f bounds."))
         if not self .is_ empty(row, col) :
           raise(ValueError(" Cell already occupied."))
         sel f ._grid)row][col] =player

   def_get_CELL (self,	row: int, col: int) ->Optional[Player] :
       """
         Gettheplayeratagivenposition.

         :param row: Therow coordinate.
        :param col: Thecolumncoordinate.
        :return: ThePlayeratthepositionor Noneif empty.
        :raise: ValueErrorifthecoordinatesareout of bounds.
        """
         if not self.in_bounds(row, col) :
           raise(ValueError("Coordinate out o f bounds."))
         returnself._grid)row][col]

    def to_mat r i xc (self) ->L i st [List [Optional [Pl a yer ]]]:
        """
         Return a deep copy of the internalgrid representation.

         :return: Anewlist oflistsrepresentingt he current boardstate.
        """
         return [list(row) forrow inself._grid]