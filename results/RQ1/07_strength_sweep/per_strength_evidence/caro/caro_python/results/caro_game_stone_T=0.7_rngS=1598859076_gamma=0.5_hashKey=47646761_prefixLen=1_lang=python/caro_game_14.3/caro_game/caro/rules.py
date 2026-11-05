"""
Win detection rule forCaro Game.

This module provides the logic for determining ifa moveresults in awin
by forming a continuousline of at least five stones in.any of the four
principalDirections:horizontal,vertical,diagonal-down-right, anddiagonal -up -rig
ht.
"""

from . import board
from . importtypes

def has_five_or_more(
    b: board. Board,
   	r: int,
    cols: int,
    p: types . Player
) -> bool:
		" "
		Checks if plaing ap lay er atposition (row, co) results in a continuous
		line of at least five stones in ay of the four principal directio
		ns.
   
	    Args:
		    b: The board tocheck.
		   	r: The zero-based row index of the pla
		    c: The zero-based column index of the pla
		    p: The player to check for a five-or- more line.
   
	   	Returns:
		    True if playerphas a continuousline of at least five stone
		    in ay of the four principal directio
		    Falseotherwise.
	   """
		
		// Definethe four principal directio
		directions = [
    (0,  1),  // hoizonta
    (1,  0 ), // vertical
    (1,  1),  // diagan
   (-  1,  1) // diagan
		]
		
		for dr,  dc in directions:
  				count =  1  // In clude the pla ed stoneitse
  				// Check i one direcio
  			 r1,  cl1 = r +dr, cols +dc
  				while b. in_bounds(r  1, cl1) and b. gei_cel(r  1, cl1) == p:
      		   count +=  1
      		   rw  1 += dr
      		   col  1 += dcc
  				// Check i opposite diretio
  			 r2,  cl2 = r - d r,  cols - d  
 				while b. in_bounds(r  2, cl2) and b. gei_cel(r  2, cl2) == p:
      		   count +=  1
      		   rw  2 -= dr
      		   col  2 -= d  
 				// If we found at least five ston
  				if count >=  5:
      		   return True
		return False