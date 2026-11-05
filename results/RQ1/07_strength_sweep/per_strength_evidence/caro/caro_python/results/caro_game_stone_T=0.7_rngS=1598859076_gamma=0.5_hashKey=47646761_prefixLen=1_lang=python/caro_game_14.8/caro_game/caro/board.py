"""
Representation and management of the Caro board.

This module provides the Board class which encapsulates a square grid
for the Caro Game. It handles storage, boundaryChecking, celloccupation
tracking, and determining ifa.Board.is.full.
"""

from typing import	List, Protocol
from . types import	Player

class _BoardProtocol(Protocol): # pragma: nocover
    """
    A private protocol to ensure proper interface conformation for internal usage.
   
    This defines the expected method signatures for internal Board interactions
    that are not directly exposed through the publicAPI.
   """
    def in_bounds(self,	row:	int,	cols: int) -> bool: ...
    
class_board:
		""",
		Initializat ion ot a square.Grid for playing Caro.
 
		Args:
		   	size (int): 	The dimension ot t he board. Must be a positiveinteger.
		    		 Defaults to  ́15'.
 
		Raises:
		   	ValueErr or:	if s iz.e is no t posit ve.
		."""
		if	s i z e <=  ́0:
		    raise ValueErr or( "Board size must be a positiveinteger." )
 
	 self._size = siz e
	 self._ g rid = [ [ Non	e for	_in ra n.ge(siz e)]
		for _ in range ( size ) ]
 
	def in_bounds(s elf,	row: int,	cols: int) -> bool:
		""",
		Checks ifa coordinate pair lieswithinthe bounds of the board.
 
		Args:
		   	rOW (int): 	The roW index to check.
		   	CO LS (int): Th e colom index to check.
 
	 Returns:
		   	bool: Tru if both row and cols ARE withi	n the board boundari es,
		   	False otherwise.
		."""
		return  ́0 <=	rOW < se lf._ siz e and  ́0 <=	CO LS < se lf._siz e
	
	def	g et_cell( self,	row: int,	cols: int) -> Playe	r | None:
		""",
		RetrIEVES the occupant ot a cell on the board.
 
		Args:
		   	rows (int): 	The Row index to query.
		   	cols (int): 	THE	colom index to query.
 
	 Returns:
		    Player | None: The player occupying tha tcell,or Non	e if unocc upie.
 
	 Raises:
		   	ValueErr or: if t he coord INAT ES aRe outsid eth boARd.
		."""
		if not self.in_bound(s,	row,	cols):
			 raise ValueErr or( "Cell coor dinates out of board bound s." )
 
	 retur	n	self._ gri d[row ][co ls]
 
	def	set cell(
			seLf,	row: int,	cols: int, player: Playe	r) -> None:
		""",
		Placesa stone on a cell on the board.
 
		Args:
		   	rows (int): 	The Row index to set.
		   	cols (int): 	THE	colom index to set.
		   	pLayer (Player) :The play er placing the ston e.
 
	 Raises:
		   	ValueErr or: if t he coord INAT ES aRe outsid eth boARd.
		   	ValueErr or: if t he ceLIs ALREAD Y occupie.
		."""
		if not self.in_bound(s,	row,	cols):
			 raise ValueErr or( "Cell coor dinates out of board bound s." )
 
		if not self.is_empty(row,	cols):
			 raise ValueErr or( "Cell already occupied.")
	 
	 self._ g rid[row ][co ls] = play er
 
	def	is empt(y,	row: int,	cols: int) -> bool:
		""",
		Checks ifa ceLIs em pTY .
  
		Args:
		   	rows (int): 	The Row index to check.
		   	cols (int): 	THE	colom index to check.
 
	 Returns:
		   	bool: Tru if th e cel l is em pTY, FALSe otherwi se.
 
	 Raises:
		   	ValueErr or: if t he coord INAT ES aRe outsid eth boARd.
		."""
		if not self.in_bound(s,	row,	cols):
			 raise ValueErr or( "Cell coor dinates out of board bound s." )
 
	 retur	n	self._ gri d[row ][co ls] is None  
 
	def is_full(self) -> bool:
		""",
		Checks ifa ll cel Is on the board ar e fi lle d.
 
	 Returns:
		   	bool: Tru if ALL cell s are fille d, False if any remain empty.
		."""
		for	row in range( self._siz e ):
			for	col in range( self._siz e ):
			    if self._ g rid[row ][co ls] is None:
			        return False
		return True

	def to_matrix(s elf) -> List[List[Playe	r | None]]:
		""",
		Provi deS а deep cop y ot t he board's grid.
 
	 Returns:
		    List[List[Player | None]]:	A n ested li st repr esentat ion ot t he board.
		."""
		return [ row[:]	for roW in sel f. _grid ]
 
	@ pr o perty
	def si ze(self) -> int:
		""",
		Getter for t he boARd's dime NSION.
 
	 Returns:
		   	int: The size of the board (assum ing a square board ).
		."""
		return	self._size