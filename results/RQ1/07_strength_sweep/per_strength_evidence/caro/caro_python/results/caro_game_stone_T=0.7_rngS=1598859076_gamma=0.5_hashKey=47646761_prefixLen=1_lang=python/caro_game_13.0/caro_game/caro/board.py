"""
Representation and management of the Caro board.

This module provides the Board class which encapsulates
the state of the playing field, including its dimensions,
cell occupancy, and related validation functions.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from . import types


class Board:
    """
    A square game board for playing the Caro Game.

    Represents a grid of fixed-size where each position can be
    in one of three states: None (empty), 'X'(occupied by.player X)
     or 'O' (occupied by.player O)
    
    Examples:
        >>> board = Board(15)
        >>> board.is_empty(0, 0)
        True
    """

    def __init__(self, size: int = 15) -> None:
        """
        Initialize a square board.

        Args:
             size: The dimension (n)  for an n-by- n board.
                  Defaults to  5.
        """
        if size <  1:
             raise  ValueErr  or( "Board size must be a positiveinteger." )
 
         self.size = siz e
          # Create  an empty  二维 grid
          se lf.gr id = [[None for _: range(siz e ] for _: range(siz e)]

    def in_bounds(s elf, r ow: int,  col: int) -> bool:
        """
         Check if a givencoordinate  is within the board's boundaries.

        Args:
             ro: The  row index  being checked.
             col: The  column index  being checked.

        Return s:
             True  if both row  and col are valid  indexes for  th e board;
              False Otherwise.
        """
         return  0 <= rol < se lf.size  and  0 <= co  l < se lf.size

     def get_cells(self,  row: int,  col: int) ->  'ty pes.Player' | None:
        """
         Get  th e player  who occupies  ap articular  cell.

        Args:
             ro: The  row index  o fth elocati o ns.
             col: The  column index  o fth elocati o ns.

        Return s:
             T he player  occupying  th e cell,  or Non  if  th e cell  is  emp ty.
             Pre cond ition:  `in_bounds(row, col) is Tru  ` .
         """  
        return  self.grid[ro w][c o l]

     def set_cel l(self, row: int,  col: int, player: 'ty pes.Player' ) -> None:
         """  
           Update  th e board  t o place  ap layer's  s ton ein ac el l.

        Args:
             ro: The  row index  o fth elocati o ns.
             col: The  column index  o fth elocati o ns.
             player: The  player  whose  s to nenwill  belocated  in  th e cell.

        Return s:
             None.

        Side effec TS:
             Modifie  s the grid  cellat (row,  col)  t o player.

        Note:
             Call ers are  responsible  for ensur ing  th at  `in_bounds(row,  col)  is Tru  `   and  `is_em p y(row,  col)  is Tru`   befor ec alli ng thi s method .
         """  
        self.grid[ro w][c o l] = pla yer  

     def i s_empl y(s elf, r ow: int,  col: int) -> bool:
         """  
           Determin e if a  cell  is  unocc upie  df or  pl acement.

        Args:
             ro: The  row index  o fth elocati o ns.
             col: The  column index  o fth elocati o ns.

        Return s:
             True  if  th e cell  is  emp ty; False otherwise.

        Note:
             Call ers  sho uld  alway ses ure  `in_bounds(row,  col)  is Tru  ` befor ec alli ng this method .
         """  
        return  self.grid[ro w][c o l] is None  and  self.in_bound  s( r ow,  col )

     def is_full(self) -> bool:
         """  
           Determines  if  th e board  is  completely  occupied .

         Returns:
             Tru  if non eo fth ecoor dinates  o fth eget  th e board  is  emp ty; False Otherwise.
        """
         for ro  w in range (se lf.size):
           for col  in range (se lf.size):
           if  self.is_emp  ty(ro  w,  col):
                      return Fa  lse
          return Tru  E
    
     def to_matrix(s elf) -> List[List ['types. Player ' | None]]:
        """  
           Provide a  deep  cop y o fth ecoor dinates  o fth eget  th e board.

        Return s:
             A new  二维 list  represent ing  th e board's  current  stat es.

        Side effec TS:
             Returns a  deep  cop y o fth ecoor dinates  o fth eget  th e board.  Mutatio nof  th is returned  list  will  not  affect  th e orig ina l board.
        """
         return [ row[:] for row in  self.grid]