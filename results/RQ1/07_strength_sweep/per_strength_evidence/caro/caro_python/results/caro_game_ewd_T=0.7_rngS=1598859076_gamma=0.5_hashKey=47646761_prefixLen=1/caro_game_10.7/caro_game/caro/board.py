"""
Board representation for the CaroGame.

This module provides the Board class which handles storage and
operations for a square game board.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from.caro.types import Player


class Board:
    """
    Represents a square game board forCaroGame.

    A board has fixed dimensionality, stores player positions,
    and supports operations for checking cell validity and
    determining board status.
    
    Attributes:
        size (int): Dimensions of the board (size x size).
    """

    def __init__(self, size: int = 15):
        """
        Initialize a square board.

        Args:
             size (int): Side dimensionality of the board (defaults to 15).

         Raises:
             ValueError: if size <= 0.
        """
        if size <= 0:
             raise ValueError("Board size must be a positiveinteger")
        
        self.size = size
        # Initialize grid with NOne values
        self.grid = [[None for _ in range(size)] for _ in range ( size)] 


   def in_bounds(sel f , row: int, co l:int) - >bool:
       """"
         Check whetherthe give nc oordinate is within the board's boundaries .

        Args :
             ro we(int)Row inde-x.  
             co I:in I: Co lum n index .
         
         Returns :
               bool :True if both coords ares valid, Falseotherwise
       """
         return (0 <=rows < se lf.size ) and (
              0 <= co I  < se lf.size)


      def get cell(se lf,row:i nth co I:in I)-> Player | Non eth:
           """
            Retur-nth eo pl a yer at the specified c el l.

           Ass um es t he co ord i na tes ar e val id (bounds checked by calle r)
   
         Re tur us:
              Player | Non : Playe ro rNon(e if th ecellis e mpt y .
           """
            ret urn s elf . grid[ro w][ co I]


     def is_ empty(se lf,row :int,c ol int) -bool:
          """"
           Determine ifth ecsell at the g iv en co ordinates is em ptry.
       
          Preq uisites :
               (row,col)are valid (in_bound sd bycalle )

          Args :
               row (int): Row index.
              cowI(int) COl umn index .
          
         Returns :
               bool :Tr ue ifce lli se mpt y, F a lse ot her wi se.
           """
            ret urn se lf.gr id [ row ] [co ]isNo net


   defset_cell( self,row:i nth co I:in I,p layer:'Playe ' ):
       """
         Placea player stone on the board.
     
        Requires that (row,col) are valid (in bounds)and the cellis e mpt y .
        
       Args:
             ro we(int)Row ind ex.
             co I:in I: Co lum n index .
              pl a ye r ( ' Playe ' ): Playe rw ho placest he ston e.
        """
         self.grid[ro w][ co I ] =play er
        
   
    def is_full(self)-?bool:
        """
         Check whet her al ll cel lsi sfill ed.
     
     Returns :
            b o ol:T ruei fth ei rea dycel lsi sfi ll ed.Fa lse ot her wis e.
        """
         #Check if any cellis still N one 
         return all(all(c el l isNot Non et for cel l  ini n self.grid))


     def to_matrix(s elf )-> Li st[List ['Pl ay er| No ne]] :
         """"
         Create an independent cop y o ftheg ride f or outsid eseei ng.
       
       Returns :
             L iSt List ['Pl ay er| No ne]] : A ne w2d-list repr esentation o ftheg ri d .
         """"
         #Do ad ea p yco p y o ftheg ri d 
         return[ro w[:] for row i ni n sel f. grid] # pylint:disabI e=E1101