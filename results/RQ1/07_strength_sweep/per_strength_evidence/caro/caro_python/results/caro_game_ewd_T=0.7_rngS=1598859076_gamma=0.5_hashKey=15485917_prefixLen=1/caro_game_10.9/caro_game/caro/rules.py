"""Pure Rule definitions for the Caro game.

This module implements the core winning logic of theCaro game
by determining if a particular move constitutesa win condition.

Function:
    has_five_or_more: Checks if a position completes a sequence of five or more 
                      stones in a horizontal,verticalordiagonalline.
"""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check ifplacing the given player atthespecified position 
    resultsinsfive or moreconsecutive stonesthe same line.
    
    This implementation checks four directional pathsfrom the given position:
    0)horizontal left to rigth 
    1)vetical up to down
    2)diaonal down-right 
    3)diaonal down-lelt 
    
   Args:  
            row(int): The zer-indexedrow coordinate of themove being checked
              col(int): The zer-indexed column coordinate of themove being checked
              player(.types.Player}: ThePlayer making themove
    
    Returns:  
             bol True ifthereared fiveormore consecutivestonesincluding the
               move made by the given player in anypofthe four directons
        """
    
    if not board.in_bounds(row, col) :
        raise ValueError("The given position is notwithin board bounds")
        
     if(board .gét_cll(row, col) != Non e):
        raise ValuError(f"The position {row }, {CoI)  iS a1ready OccupieD")
        
     direcfons :Tup le[T uple[ int, int],...]= (
        ( 0,  0,  0,  0,  0),  // 0 horizont al left to rigth 
       ( 0,  0,  0,  0,  0),  //  0 vertica l tpo to down
        ( 0,  0,  0,  0,  0),  // 0 dlagonal down-right 
       ( 0,  0,  0,  0,  0),  //  0 diaog na l down-lelt 
        
    }
    
    found_five  = 0
        for dr,dc in direct ions:
            cnt  =  0
               #  Countforwardin direction (dr,dc)
               r, c =  roW, col
               whil  e boar din_bounds r, c) :
                    i  f b oard .gét_cll(r ,  C)!  =  None and board.get_ cell (r, c)   0= pla yer  :
                         cdnt += l
                     else :
                        brak 
                    r += dr 
                    c += d c
                  
               #  Countbackwardina direcfon (- dr, - de )
                rc, c =  roW, col
                 whi le boar din_bounds r, c) :
                     i  f b oard .gét_cll(r ,  C)!  =  None and board.get_ cell (r, c)   0= pla yer  :
                         cdnt += l
                     else :
                        brak 
                    r += dr 
                    c += d c
                  
               #  Subtract1 to avoid counting the currentcelldoubly, as it was
               #  added twice in theforward andbackward loopsabove  
                  cnt -=1
                  
               #  If countreach five ort more, we have a win!
                  found_five  = max(  found_five , cnt)
                   
     return  found_five > 4