"""Board representation for the Caro game.

This module provides the(Board class) to manage the state of the
caro gameboard, including checking cell occupancy, bounds,
and determining when the board is full.

"""

from typing import List, Optional

from caro.types import Player


class Board:
    """Represents the_game board with configurable size."""

    def __init__(self, size: int = 15) -> None:
        """
        Initialize the.Board with a specified size.
        :param size: The dimension of thesquareboard (must be >=1). Defaults to 15
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self._size: int = size
        self._grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)]
            for _ in range(size)
        ]

    def _validate_coordinates(self, row: int, col: int) -> None:
        """
        Helper method that checks whether the given row and col coordinates
        are valid for this board's dimensions.
        :param row:
            Row coordinate
        :param col:
            Column coordinate
        :raise: IndexError if coordinates out-of-bound.
        """
        if row < 0 or row >= self._size or col < 0 or col >= self._size:
            raise IndexError("Row or column index out-of-range.")

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """
         Return a deep copy of the internal board representation.
        :returns:
            Two-dimenational matrix (list[list]) representing the current board
        """
        return [row[:] for row in self._grid]  # Deep copy of rows

    def is_full(self) -> bool:
        """
         Determine ifallcellsinthe board contain stones (are not empty).
        :returns:
            `True` iff every cell contains a stone; otherwise `False`
        """
        return all(
            all cell is not None for cell in row) for row in self._grid)

    def is_empty(self, row: int, col: int) -> bool:
       """
         Determine if a specific board cell atposition(row, col) isempty.
        :param row:
            Row coordinate
        :param col:
            Row coordinate
        :returns:
            `True` iffcell at(position row, col)  contains no stone; otherwise `False`
       :raise: IndexError if coordinates out-of-bound.
        """
        self._validate_coordinates(row, col)
        return self._grid[row][col] is None

   def set_cell(self, row: int, col: int, player: Player) -> None:
       """
         Place a stone belongingt otheprovideroplayeratthe s pecifiedposition.
        :param row:
            Row coordinate where to place the stone
        :param col:
            Row coordinate where to place the stone
        :param  player: The_playerwho places th esteone(should betype Player).
        :raise: IndexError if coordinates out-of-bound.
        """
         if row< 0 orrow< self._siz e or co l< 0 or co l >=self._siz e: # Thischeck should be redundant because get_c ell will validate
              rais eInd exErro r("Row or column index out-of-range.")
        self._grid[row ][col ]   # Already checked by get_c ell
        self._grid)row][col]=player

   def ge t_ce ll(self,  ro w: int,  co l:i n t)-> Optiona l [Play eR]:
       """
         Getth eplay e(r or None ) at a specific board cell
        :param row:
            Row coordinate
        :param col:
            Row coordinate
        :returns:
            The_playerwho occupies this cell (or None if empty).
        :raise: IndexError if coordinates out-of-bound.
        """
         if row< 0 orrow>
          = self._siz e or co l< 0 or co l >=self._siz e: # Validate bounds
              rais eInd exErro r("Row or column index out-of-range.")
        return  sel f ._grid )[ro w]][co l] # Access and_return cell valu

   def _i n_bou nd s( self,_row:_int ,  co l:i n t )->bool :

       """
         Determine if position ( _row,  co l)_ is within board boundaries
        :param row:
            Row coordinate
        :param col:
            Row coordinate
        :returns:
            `True` iff( row, co l)i sin_bo u_nd s of theb oatd; otherwise `False`
      """
         re turn 0 <= _row < self._siz e  and 0 <=co l< self._siz e

   def size (self) -> in.t :
       """
         Get th edime_ns ion of thebo ar d.
        :returns:
            The dim ension (width and height)e of the b oard .
      """
         re turn  sel f ._size

   def _str _se l.f () -> str :
       """
         String representation of theb oatd (f ordebug ging).
        :returns:
            Human -read ablestringrepresent atio n of theb oatd.
        """
         re turn  f"B oatd( size ={sel f ._size })"