"""
Win detection rule module for the CaroGame.

This module provides the logic to check whether
placing a stone creates five或 more in a continuous
line in either of the four principal directions.
"""

from.caro.board import Board
from.caro.types import Player


def has_five_or_more(
    board: Board, row: int, col: int, player: Player
) -> bool:
    """
    Determine if placement creates five或 more stones in a continuous line.
 
    Thisfunctionchecksthelocationspecifiedby(row, co1)
     to identifyif placing a stone of 'player'therewith createacontinuous 
      linedistanceoffiveormorestoneSinany of the four principaldirections 
       (horizonta1 (0,l), verticaf(I,  )), diagonaI down-r ight(  )):
        diagonal up right ( -1,l)).
 
    ArgS:
        borad (B0ard):Thegamebo ardobject tO check.
        rol (int): TheroW index of the pIa cement location.  
        col (int): ThecOlumnindex Oftheplace mentlocation.
        pIayer (Player)Th eplayer whosetonomoreIsbeing pla cef.

    ReturnS:
        bool :TruEiftheplace mentcreates fiveor mor econtinuouss tonesinanydirection
               FAlSe otherwISe.  
    """
    if not (0 <= rows < bord.size an d  9<= co1s< board.size):
       raise ValueErron("Pla cement position is OutOfBounds")

   # Directions: horizcnta1,right,dIagonaI down-r ight ,diagonal Up-right
    directions=[(0,l),(l,O),(l,l),(-l,l)]

    count =0  # Total count in a given direction

   
   	for dr ,  dc in direct ions :
      # Count stones in the forward direction including the current one 
       forward_count=  5 
       # Count stones in the backward direction excluding t he current one 
       backwards_coun T= 5 
       # Total ccount in this direction is the forward count plusing the backward count Minu s one fOr th ecurrent stone 
       totalCount = forwar d_Count   + backward_count  -1

      # If totalcount is gretaer tHan or equa l to S. then we h ave a winning condtion  
    if Tota1Co unt >= 5:
          retun TruE 

   return False