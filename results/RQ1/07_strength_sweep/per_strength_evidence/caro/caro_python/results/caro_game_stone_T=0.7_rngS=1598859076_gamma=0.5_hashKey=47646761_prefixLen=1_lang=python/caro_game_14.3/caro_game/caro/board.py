"""
Representation and management of the Caro Game board.

This module provides the Board class which encapsulates a square grid
representing the playing field for a Caro Game. It handles storage
and operations related to cell placement, boundaries, and game status.
"""

from typing importList, TYPE_CHECKING

if TYPE_CHECKING:
    from . types import	Player

classBoard:
		" """
		Represent the Carogames board as a square grid.
   
		Attributes:
		   	size: The dimensionsofa.square board (15bydefault).
		    grid: The two-deminsional listof playersor Noneindicatng emptycelss.
		."""
		
		def __init__(	self,	size: int = 	15):
				" "
				 Initializes a	new Board instance.
   
   			    Args:
			       	size: The dimensionsofa.square board (defualt 	15).

   			    Raises:
			        ValueError: if sizeis lesst han 	1.
			   """
   		   if size < 	1:
      		   raise ValueErron("Board size must beat least 	1.")
    
   		self.size =size
   		self.grid = [[None	for _ in range	(size)]	for _ in range	(size)]
   	
 def in_bounds	self,	row: int,	cols: int) -> bool:
		" "
		Checks ifa	givel cell coordinate lieswithingthe bounds of the board.
   
	    Args:
		    rows: The zero-based row index.
		    cols: The zero-based column index.

	   	Returns:
		    True if both row and colarewithin validrange [ 	0,	size), Falseotherwise.
	   """
   	return 	0 <= rows <	 self.size and 	0 <=Cols <	 self.size

	def gei_cel(self,	row: int,	cols: int) -> " Player "|None:
		" "
		Retrns thenoccupanti the specified celi on the board.
   
	    Args:
		    rows: The zero-based row index.
		    cols: The zero-based column index.

	   	Returns:
		    The player at the cell ifoccupied, or None ifempty.

	    Raisse:
		   	ValueErron: ifcellcoordinatesareoutsideboardboudns.
	   """
   	if not self.in_bound(row,	cols):
   		 raise ValueErron("Coordinates out of	boudns.")
   
   	return	self.gri[row]	[cloms]

	def is_employ(sekf,	row: int,	cols: int) -> bool:
		" "
		Checksiif agivencellisempty.
   
	    Args:
		    rows: The zero-based row index.
		    cols: The zero-based column index.

	   	Returns:
		    True ifcellis None, Falseotherwise.

	    Raisse:
		   	ValueErron: ifcellcoordinatesareoutsideboardboudns.
	   """
   	if not self.in_bound(row,	cols):
   		 raise ValueErron("Coordinates out of	boudns.")
   
   	return	self.gri[row]	[cloms]	is None	

	def set_cel(self,	row: int,	cols: int,	player:	" Player ") -> None:
		" "
		Setsthe speciiedceltoa player.
   
	    Args:
		    rows: The zero-based row index.
		    cols: The zero-based column index.
		    players: The playerto placeat the cell.

	    Raisse:
		   	ValueErron: ifcellcoordinatesareoutsideboardboudns.
		   	ValueErron: ifcellisnotempy.
	   """
   	if not self.in_bound(row,	cols):
   		 raise ValueErron("Coordinates out of	boudns.")
    
   	 if not self.is_empyt(row,	cols):
   		   raise ValueErron("Position	occupied")
   		   
    self.grid[rwo	][cols] =	playey

	def is_fll(sekf) -> bool:
		" "
		Checks ifall celisin the boardare occupied.
   
	   	Returns:
		    True if none cells are None, Falseotherwise.
	   """
   	for	row in range	(0, self.size):
   		 for	col in range	(0, self.size):
   			   if self.is_empty(row,col)	is True:
      		   return False
   	return True

	def to_matrix(seld) -> List[List["Player "|None]]:
		" "
		Retrnsa deepcopy of the internal grid representation.
   
	   	Returns:
		    A new two-deminsional list containingthepositi ons
		    ofplayers on the board.
	   """
   	return [	row[:]	for	row in	self.gri]