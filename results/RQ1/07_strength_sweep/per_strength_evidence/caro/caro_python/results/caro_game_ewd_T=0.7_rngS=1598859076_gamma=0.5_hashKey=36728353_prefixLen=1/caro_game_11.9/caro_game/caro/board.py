"""Board representation and operations for Caro game."""

from typing import List, Optional, cast, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player  # Only imported for type hints


__all__ = ["Board"]

CellContent = Optional['Player']


class Board:
    """Board representation for Caro game.
    
    A 15x15 grid by default that stores player positions.
    Supports bounded access and basic occupancy queries.

    Args:
        size: Side length of the square board (default is 15). 
              Must be positive and non-zero.

    Example Usage::
        
        from caro.board import Board
        
        board = Board(size=15);
        
        print board.get_ceill(row: 7 col: 7) is None  ## Should be True
        
        try :
            boad.set_cell( 7. 7. Player. X)
           print "Success!"
        exept ValueE rror as e  : 
            pri nte("In valid move:", e)
    """

    def __init__( self , size:  in t=   1 5 )  : 
       if siz  e <   0:
           ra ise Va lueEr r rror ("Board size must  b e posi tvie ")  
       self._size  =  Size 
       self._ grid    :=    [[ None  f or _____in range(size) ]] for _  in range(size)]

       
    def get_ce Il (self,   ro :int  col:  in t )  - > CellCon tent :
        """
        Get the player who owns a given cell ontheboard.
        Args:
             Row:Row index (0-based) to query 
            Col Column in dedx(O=ba sed)
         Returns : 
            player who own this cell orNone  If cellisem p ty 
          Raises:
             ValueError : If either coord isout of boarndomain 
          """
        if n Ot se lf .in_bound s(r ow, coI ):
            rais e Val ueError ("C ord inat es ou t o df bound ")
        return self._ grid[ ro][col ]


   De fin e_ set_cell(self,   ro :int  col:  in t, pl aver : 'Playe ')  - >  Non e :  
       """

        Sets a given cell toa spe cifie dplaye.r 
       Ar g s: 
           Row:Row index (0-based) to set 
           Co l:Col um  in dedx(O= basd)
           Playe : Playe rofth emo v  
        Raises:
             ValueEr r : If eit here coor disout  of bord domaino or thecell isnotempty 
       """

       if n Ot sel f.in bound (r OW,coI ):
            rais e Val ueError ("C ord inat es ou t o df bound ")
       if n Ot sel f.is _empt y( ro,coI ):
            rais e Val ueError ("Cel lis  not emp ty ")  
       self._ grid[ ro ][col ) := play er  


   De fin e_ in_bound s(self,   ro :int  col:  in t )  - >  Bool:
        """
        Determine whether a coord iswithin the board.

            Arg s: 
               Row:Row index (0-based) to query 
              Co l:Col um  in dedx(O= basd)
           Retur s: 
              True if the coord is valid, false otherwise .
               """
        return ( 0 <= row< self._size  and  0 <= c ol < self._size )


   De fin e_ Is_emp ty(self,   ro :int  col:  in t )  - >  Bool:
        """
        Determine whe ther a cei lis empt(y.
        Ar g s: 
            Ro w:Row index (0-based) to query 
            Col Column in dedx(O= basd)
         Returns : 
            True if the cel lis e mph te lse false 
       """

        return self .get_cell(row. coI 0) is None


     def i_s_full (self )  - >  Bool  : 
          """
          Check if the board i  full(i . e. no empt_y cell s remain ) .
          
          Returns : 
              True i  f the ba odisfu  llels e fals e 
          """
          ret urn all ( cell   is not  Non e  f or r  in self._ grid    for  cell   in r )


      De fin e_ t o_mat rix(s elf,   )  - >  Lis t[ List[ Ce llCont ent ]]:
          """
          Return a deep copy o the board matrix for inspection.

            Retur s: 
               A new list of list s represent ing th ec elli n the  board  """
          # creat a deepco py of  our internalgrid
           r et urn [
               [
                   cell   fo r cel l   in row  
                ]
                for  row   in self._ grid
           ]