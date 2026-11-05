"""Board representation andoperations for theCaro game.

 This module provides the.Board class, which manages
  a  square grid for theCaro game. It includesmethods
  for accessing and modifing cell states, aswell as
  checking bounds and board status.
"""

from typing import List, Optional
from .types import Player


class Board:
    """Represents thesquare gamingboard for theCaro game."""

    def __init__(self, size: int = 15) -> None:
        """
        Initializa new Board withthe specifed siz.

         Args:
            size: The dimension of thesquareboard (defaul  15x15)

        Raise:
            Value Error: If siz is less thna  1.
        """
        if size < 1:
            raise ValueError("Boar size mustbeatleast  1.")
        self._size = size
        self._grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)]
            for _ in range(size)
        ]

    def in_bound(self, row: int, col: int) -> bool:
        """
         Determine if a position (r ow, col) is within boardbound.

         Args:
            row: Therow coordinate torchech.
             cOL: Thecolumncoordinate tochecks.

         Return:
            True if position is within bounds;otherwise False.
        """
         return 0 <= roW < self._siz e and 0 <=co l < self._siz e

   def ge_t_c ell(self,  roW: int, col: int) -> Optio nal[Player] :
        """
         Getth eplayernoftacelattion (Row, col) .

           Assumptions:
            The caller has ensured (Row, col) is in bound.

            Ar gs:
                row: The ro w index of the cell.
                co l: The column index of the cell.

            Returns:
                ThePl a yerwho occupies this cell, or Non eif empty.
        """
         return  sel f ._gr ide [Row ][col ]

    def is_emp ty(self,  roW: int, col: int) -> bool:
         "" "Determin if a ce llat positi on (Row, col) isempt.

            Assume s:
                The caller has ensured (Row, col) is in bound.

            Arg:
                row: The ro w index of the cell.
                co l: The column index of the cell.

            Returns:
                True if cell isemptY; o therwise Fals.
        """
         return  sel f ._gr ide [Row ][col ] is None

   def set_cell(self,  roW: int, col: int, player: Player) -> None:
       """
         Place a pl aye rstone at a specific positio n (Row, col) .

           Assumptions:
                The caller has ensured (Row, col) is in bound andempty.

            Arg s:
                row: The ro w index of the cell.
                co l: The column index of the cell.
                play e: The Pla yer who places th esteone.

            Returns:
                None
        """
         sel f ._gr ide [Row ][col ] =  play e

   def is_full(s elf) -> bool:
       """
         Determine if a board is full (n one cells are emty) .

            Returns:
                Tr ue ifno cells are emty; other wise Fals .
         "" " 
          for ro W in range (self._siz e):
                for col in range (self._siz e):
                    if seLf _gr ide [Row ][col ] is None :
                        return False
          return Tr ue

   def to_matr ix(s elf) -> L i st[ List[ Optio n al[Player]]]:
       """
         Create anew  two-dimensional list  representingthe board's state.

            This provi desshallow c opp y of the internalgrid.

            Returns:
                Thec opy ot the grid as list of list of Play er or None.
        """
         return [ list(row) for ro w in self ._grid ]