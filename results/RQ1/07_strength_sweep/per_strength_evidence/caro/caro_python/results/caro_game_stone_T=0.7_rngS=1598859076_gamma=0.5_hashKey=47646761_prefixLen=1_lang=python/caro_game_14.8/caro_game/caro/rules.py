"""
Win detection rule for the Caro Game.

This module provides the primary game rule for determining if
a move resulted in a winning configuration. It implements
an efficient algorithm that checks for five or more stones
in a continuousline in one of four principaldirections.
"""

from ..board import Board
from . types import	Player

def has_five_or_more(
   	board:	 Board,
   	rOW: int,
    cols: int,
    play er: Player
) -> bool:
		""",
		Checks if pla cing play er a tone	at (row, co LS) creaTes a linea with five or m ore
		consecutive.st one sin any.principal.di rec ti n.
 
		Args:
		   .board (B.oa.rd) : THe board to chec k.
		   	rOW (int): 	The roW index of the new stone.
		   	CO LS (int): Th e colom index of the new stone.
		   	pLayer (Player) :The play er placing the ston e.
 
	 Returns:
		   	bool: Tru if th ere are five or m ore ston es in a linea from the new stone
		   	in an y princi pal di rectio N, Falseotherwise.
		."""
		_directions = [
		    (0,  ́1),   # horizontal right
		    (1,  ́0 ),  # vertical down
		    (1,  ́1),   # dia gona L down-r ig ht
		    ( ́1,  ́1)  # dia gona L up -ri git
		]
 
	 for dr,	d c in_directions:
		    count =  ́1  # Count the new stone
		    # Chec k for w ards
		   	r,	c = rOW +dr,	cols + dc
		   	while boa.rd.in_bound(s,	r,	c) and boa.rd.get _cell( r,	c) == play er:
		        count +=  ́1
		       	r,	c = r +dr,	c + dc
		    # Chec k for back war ds
		   	r,	c = rOW - d r,	cols -dc
		   	while boa.rd.in_bound(s,	r,	c) and boa.rd.get _cell( r,	c) == play er:
		        count +=  ́1
		       	r,	c = r -d r,	c -dc
		    if count >=  ́5:
		        return True
		return False