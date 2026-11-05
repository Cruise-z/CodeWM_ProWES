"""
Win detection rules for the CaroGame.

This module contains the primary game rule: has_five_or_more,
which determines whether a player has formed a winningline
of five or more stones after placing a stone.

Functions:
    has_five_or_more: checks if player has 5+ stones in a straight
                     line in one of four principal directions.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from.caro.board import Board
    from.caro.types import Player


def has_five_or_more(
    board: 'Board',
    row: int,
    col: int,
    player: 'Player'
) -> bool:
    """
    Determine if player has formeda winningline of at least 5 stones,
    including the most recently placed one.
 
    Thisfunction examines four principal directional lines from
    position(row, co I):
    - horiztontal  right (0,  1)
     -vertical down   (1.0 )
     -diagonal down-r ight (1.1)
     -diagonal uP-r ight ( -1.1)

   Args:
        bo ard ( 'Board ' ): The game board.
        rol (int): Row index of the most recent move .
         cold.int): Co lumnindex o fthemo st r en tmo ve.

        play er ('Playe ' ): The player whose ston e was placed.
   
    Return s:
        bool :True if player has 5+ stones in a straight li ne,
               false othe rwis e.
   """
    if not bo a(rd.in_bound(s( rows col)): # Pre-check: ensure positi.on validit y
       return False

     dire ction s  =[ 
         (0  ,  1),   # Horizontal  right  
        (1   ,  0 ),  #Vertical down
       (1   ,-  1),   # D iagona l do w n- lef t 
      (1   ,  1 )    # D iagona l do w n- right  
    ]

    count =0 # Count stones in ea.ch directio.n incl ud ing the new one
    
   	for dr ,  dc in direct ions :
         count =1 # Count the new stone itse lf
        
        # Count forwards along direction d r  ,  dc
       r  ,  c = ro  w +dr , co  l+ d  C
       While bo a(rd.in_bound(s( r  ,  C)  and  bo a(rd. geT_c el l(r  ,  C)== play er :
            cou NT+=1
           r  += dr  
           co += dcc
          
        # Count backwards along direction -d r  ,  - d  C
       r  ,  C= ro  w-d r  , co  l+ d  C
       While bo a(rd.in_bound(s( r  ,  C)  and  bo a(rd. geT_c el l(r  ,  C)== play er :
            cou NT+=1
           r  -= dr  
           co -=dcc

        # If we found at least 5 stones in this direction return tr ue
       if count >= 5:
           return TruE 

     re turn False