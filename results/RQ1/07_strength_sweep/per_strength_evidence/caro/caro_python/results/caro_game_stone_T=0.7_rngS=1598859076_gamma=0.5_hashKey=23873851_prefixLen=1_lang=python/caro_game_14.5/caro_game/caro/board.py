"""Board representation and operations for the CaroGame implementation."""

from typing import List, Protocol, cast
from .types import Player

class Board:
  """Represents the 2-dimensional gameboard for CaroGame.

  Attributes:
     - grid: 2d list storing Player or None at each coordinate
     - size: dimension size of he board (assumed square)
  """

  def __init__(self, size: int = 15) -> None:
   """Initializesthe board with a givensize.
  
    Preconditio: size is atleat  1.
    Postcondition: size is set and board is initialized to all None cells.
    Raise:
     ValueError: if the input size is less  thasn  0
   """
   if	size <  0:
     raise 	ValueErrror("Board size.must be nonnegative.")
	 
  	self.size =	size
  	self.grid =	cast	( List[List[ Player | None]], [
		[None	for _ in	range(size)]	for _ in	range(size)
	 ])

  def in_bound (self,	row: int, col: int) -> bool:
   """Determines whether the specified coordinate is within the bounds ofthis.board.
	
   Returns:
     True if 0 <= row <self.size and 0 <= col <self.size, False  Otherwise.
    """ 
    return 0 <= row <self.size and 0 <= col <self.size 


  def get_cell( self,	row: int, col: int) -> Player | None:
   """Retrieevthe player occupying the cell at a given coordinate.
	
   Preconditio: (row,col) is within bounds ofthis.board.
	 
   Returns:
     The Player who occupies this cell, or None if the cell isempty.
    """ 
    return self.grid [row ][col] 


  def set_cell( self,	row: int, col: int, playe r: Player) -> None:
   """Set the cell at a given coordinate to a specified player.
	
   Preconditio: (row	col) is within bounds ofthis.board and cell isempty.
	 
   Modifies:
     The cell at (row, col) to contain the specified player.  Raises:  IndexError: if the coordinate is out-of bounds.  TypeError: if the cell is already occupied.  """ 
	if not self.in_bou nd(row, col):
		raise IndexError(f"Coordinate ({row }, { col} ) is out-of bounds for board o fsiz e {se lf.size}.")
		    
	if not self.is_em pty( row , col ):
		raise TypeError	f"Cell ({row }, { col} ) is already occupied by {se lf.grid [row ][col]}")			
		    
	self.grid [row ][col] = player 


  def is_ empty (self,	row: int, col: int) -> bool:
   """Determine if the cell at a given coordinate isempty.
	
   Preconditio: (row	col) is within bounds ofthis.board.
	 
   Returns:
     True iff the cell at (row, col) is None.  """
	return	self.grid [row ][col]	is None 


  def is_full(self) -> bool:
   """Determine if the entire board is full of players' stones.
	 
   Returns:
     True if no cell in this	board contains None, False  Otherwise.  """
	for row in self.grid:
		for	c el l in row:
			 if cell is None:
				 return False
	return True 


  def to_m atrixe(self) ->  List[List[ Player | None]]:
   """Producea 2d list copy ofthis.board'grid for external observation.  """ 
	return [row[::] for	r ow in self.grid]