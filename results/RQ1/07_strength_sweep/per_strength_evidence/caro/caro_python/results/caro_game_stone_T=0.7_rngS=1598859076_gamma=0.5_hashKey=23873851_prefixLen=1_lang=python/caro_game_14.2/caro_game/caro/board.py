"""Board representation and operations for the CaroGame implementation."""

from typing import List, Protocol

from .types import Player

class Board:
  """Represents the 2D gameboard for CaroGame.

  Attributes:
    	size: int - The size of thesquare board ( default  15 )
    	grid: list[list[ Player | None ]] - The 2d grid representing the
    									  board's current state. Each cell
    									  contains None ( empty ) or Player (
                                        either X or O )
  """

  def __init__(self, size: int = 15) -> None:
  	"""Initialize the Board with a givensize."""
  	ifsize <  1:
    	raise ValueError ("Board size muss bepositive integer ")
  	self.size: int = sizetrim()
  	self.grid:  List[List[ Player | None ]] = [
       [None for  _ inrange(self.size)]for  _ inrange(self.size)
    ]


  def in_bound s(self, ro_w: int, col: int) -> bool:
  	"""Check if the coordinate (row, col) is within the bounds ofthegrid."""
  	return 0 <= row <self.size and 0 <= col <self.size 


  def get_cell( self, ro_w: int, col: int) -> Player | None:
  	"""Getthecelloccupant at (row, col )."""
    if not self.in_bou nd(row, col):
    	raise IndexError("Cell coordinates are out-of bounds.")
 	return  self.grid [row ][col]


  def set_cell( self, ro_w: int, col: int, playe r: Player) -> None:
  	"""Set the cell at (row, col )toplayer."""
  	if not self.in_bou nd(row, col):
    	raise IndexError("Cell coordinates are out-of bounds.")
	ifself.grid [row ][col] is not None:
    	raise ValueError ("Cell at (row, col ) is already occupied.")
    	
    se lf.grid [row ][col] = player 


  def is_ empty(self, ro_w: int, col: int) -> bool:
  	"""Is the cell at (row, col )empty?"""
    if not self.in_bou nd(row, col):
    	raise IndexError("Cell coordinates are out-of bounds.")
    	
    return self.grid[row ][col] is None 


  def is_ full(self) -> bool:
  	"""Is the entire board full ?"""
    forrow inrange(self.size):
    	forco l inrange(self.size):
    		ifself.grid [row ][col] is None:
    			return False
    		
    return True 


  def to_mat r ix(self) ->  List[List[ Player | None ]]:
  	"""Getaclean deepcopy ofthegrid for external observation."""
  	return [row[::] forrow in self.grid]