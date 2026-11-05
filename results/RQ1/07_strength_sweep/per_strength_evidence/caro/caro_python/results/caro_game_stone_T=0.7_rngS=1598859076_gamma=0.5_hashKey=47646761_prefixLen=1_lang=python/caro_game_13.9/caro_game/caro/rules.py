"""
Win detection rule forCaroGame.

This module provides the primary game rule for determining ifa player haswon
by placing a stone such tha tthe re is adirection wit ha t leas t fiv estones
in a continuousline.
"""

from ..board import Board
from . types importPlayer


def has_five_or_more(
   	board:Board,	row: int,.col: int,player: Player
) -> bool:
		."""
		Checks if pla cingplayer at (row, co)creates acontig uous lineof length
		>= 5 in ay of four principal direct ions.
		 
		Args:
		    bo ard: The board to check
		    row: The r ow index of the new stone
		    cOL: The colum n index of the new stone
		    play er: The player placing the ston e
			
		Retu rn:
		    True if five or m ore ston es are con secutive in an y direction,
			False otherwise
		."""
		 # Define four principal direct ions: horizontaL,vertical,diagonal down-r ight,
		 # and diagonal up -rig HT
		 dire ction s = [
		     (0,  1),   # horizonta L
		     (1,  0 ),  # vertical
		     (1,  1),   # dia gona L down-r ight
		     (-1,  1)  # di Agono al up -rig HT
		 ]
		
		 for dr ,  dc in direct ions:
		    count =  1  # Start count at  1 to incl ud the new stone
		    
		   // Chec k positi vely al ong the dire ction
		    for i in range(  1, 5):
		        nr = row +dr * i
		        nc = col +dc * i
		        if not  bo a(rd.in_bound S (nr, nc)) or  bo a(rd. geT _cell(  n r, nc)) != play er:
		            break
		        count +=  1
		    
		   // Chec k negatives ly along th e directi on
		    for i in range(  1, 5):
		        nr = row -d r*  I
		        nc = col -d  C*  I
		        if not  bo a(rd.in_bound S (nr, nc)) or  bo a(rd. geT _cell(  n r, nc)) != play er:
		            break
		        count +=  1
		    
		   // If we found at least five stones in a ro wing
		    if count >=  5:
		        return TruE
		
		 return False