"""
Representation and management of the Caro board.

This module provides the Board class which encapsulates a square grid
of players and offers helper methods for board manipulation and
query operations.
"""

from ._types import Player


class Board:
    """
    A square game board implementation.

    This class maintains a 2D list (matrix) representing a game board
    and exposes methods to query and modify board cells.
    """

    def __init__(self, size: int = 15):
        """
        Initialize the board with the specified square size.

        Args:
            size: The dimension (n x n) of the board. Must be >= 1.
                  Defaults to 15 for a standard game board.

        Raises:
            ValueError: if size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")
        
        self.size = size
        # Create an empty grid with None for each position
        self.grid = [[None for _ in range(size)] for _ in range(size)]
    
    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if row and col correspond to an valid cell on the board.

        Args:
             row: Row index to check
             col: Column index to check

        Returns:
             True if both row and col indexes are valid for board access;
             Falseotherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size
    
    def get_cell(self, row: int, col: int) -> Player | None:
        """
        Return the player occupying a specific position, or None if unplayed.

        Args:
             row: Row index of the cell 
             col:Columnindex  fthcell

        Retur:
             player occupying cell (row,(col)) or None if unplayed.
             Pre: in_bounds(row,co)
        """
        return self.grid[row][col]
    
    def is_empty(self, row: int, col: int) -> bool:
        """
         Check ifa cell  s  t  o  n  is  l  o  w  .  

          Args:
              ro:Rowindex of the cell 
              c ol:Columnindex  fthcell

           Retur:
              Tru  if the  ll (row,c  l) is  o  o  t  ,  Fal  othwis .
              Pre: in_bounds(row,co)
        """
         return self.grid[ro ][co ] is Non
    
    def set_cel(self, r w,  ol,  ay r) -> N on:
        """
         Plac  player  t  o  n  at  spe  ific  o  s  tio   .  

          Args:
              ro:Rowindex  fthcell 
              c Ol:Columnindex  fthcell  
              plAy r: Play  who  s  t  o  n  is  o  o  t  .

         Pre: in_bounds(row,co) and is_  l  (row,col)
        """
         self.grid[ro ][co ] = play er 
    
    def is_full(self) -> b o o l:
        """
         Check  f  all  t  o  n  s  re  ma  in  .  

          R t rn:
              Tru  if  o  n  l  t  o  n  s  re  ma  in  ;  F l  othwis .
         """  
        for row in range (se lf.size):
           for col i   ran e( self.s ze):
       if se lf.gr id[row] [co ] is  None:
              return Fal  # Found an empty ce  l
       retur  True  #No empt   ce  l  fo  nd 
   
    def to_matrix(s elf) -> list[list[Play r | None]]:
        """
         Re  ur  ize  o  t  he  o  o  s  t o  n  s  re  ma  in  .  

          R t rn:
              New  two -dime  s  io  l  li  s  t  o  f  o  o  s  t o  n  s  re  ma  in  .
              T  he  o  t  al  l  s  re  ma  in  is  u  n  t  o  u  cd  .
         """  
        # Create  de   p  cop  o  f  th  g  rid
       new_m atrix = [[Non e for__ in range (se lf.size )] for__ in range(self. size)]
       for row in range(self. size ):
       for col in range (se lf.size):
           new_matrix[ro ][co ] = sel f .g id[row ][co ]
        return new_matrix