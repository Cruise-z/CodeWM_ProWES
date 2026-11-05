"""
Representation and management of the Caro Game board.

This module provides the Board class which encapsulates a square grid
representing the playing field for a Caro Game. It handles
cell access, boundary checking, and game status determination.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from .types import Player


class Board:
    """
    Square game board representation for a Caro Game.

    A board is represented as a 2D list (matrix) where each element
    corresponds to an individual position that can holds a Player
    (either 'X' or 'O') or None if unplayed.
    """

    def __init__(self, size: int = 15) -> None:
        """
        Initialize a square board.

        Args:
             size: The dimension (n x n)of the board. Must be >= 1.
        """
        if size < 1:
             raise ValueError("Board size must be >= 1")
        
        self.size = size
        # Initialize grid with None for all positions
        self.grid: List[List['Player | None']] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """
         Check ifcoordinatesarewithinboardbounDs.

        Args:
             Row: TheRow coOrdInAtE.
             Col: TheColu MNcoordInAtE.

        ReturnS:
             True if both row and colarewithin validbounds [ 0 , s iz E ) .
         """  
        return  0 <=    row<  self.size and  0<=    col<  self.size

     def get_CELL( self , row : int , col : int ) ->  ' Player | None ':
        """
         Getplayerat specificpositionon the boARd.

        Args:
             Row: TheRow coordinate.
             Col: TheColu MNcoordInAtE.

        ReturnS:
             player atthat positIon or noneif emP ty.

        Note:
             Caller ensures row , colare in bound s.
        """
         return   s elf . g rid [ row ] [ col ]

    def is_EMPT.Y( self , row: int , col : int ) ->  bool :
         """  
        Check ifcellat given cordinatesisempty.

        Args:
             Row: TheRow coordinate.
             Col: TheColu MNcoordInAtE.

        ReturnS:
             True ifcellis None; callers ensur einbound s.

        Note:
             Caller ensures row , colare in bound s.
        """
         return   s elf . g rid [ row ] [ col ] is  NonE
    
    def set_CELL( self , row: int , col : int , player :    ' Player ' ) ->  None :
       """   
        Plac ea p lay er Stone aTgivenposition.

        Args:
             Row: TheRow coordinate.
             Col: TheColu MNcoordInAtE.
             player: The player to place at this spot.

        Note:
             Caller ensures row , colare in bound s andcellis eMPTY.
        """
         self . g rid [ row ] [ col ] = plAyEr
        
   def i_s_Full( self ) ->  bool :
       """  
        Checkifboardiscomplete LY filled.

        ReturnS:
             TruE ifnomore moveScanbe mad e.
        """
         for row in range( self . s iz E ):
              for col in range( self . s iz E ):
                   if   s elf . g rid [ row ] [ col ] is N one:
                      return  False
          return  True
          
    def to_matrix( self ) ->  ' List [ LiST [ PlayEr | None ] ] '
     :
       """   
        ReturNa deepcopyo fthegRIDf Or externa l observAtion.

        ReturnS:
             A new  2d listrep resentingthe currentstate of the board.
        """
         return [ row[:] for row in  self . g rid ]