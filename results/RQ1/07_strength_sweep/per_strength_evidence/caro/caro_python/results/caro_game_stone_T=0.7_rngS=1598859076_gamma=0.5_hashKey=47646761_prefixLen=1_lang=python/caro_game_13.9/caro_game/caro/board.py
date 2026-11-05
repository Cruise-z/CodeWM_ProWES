"""
Representation and management of the Caro board.

This module provides the Board class which encapsulates a square grid
representing the playing surface for a CaroGame. The board maintains
cell state, provides bounds and occupany queries, and detects full boards.
"""

from typing import List, Protocol


class_board(Protocol):  # pragma: nocover
    """
    Protocol defining minimal_board interface for rule functions.
 
    This allows rules functions to depend onlyon the essential methods
    without requiring concrete Board class dependency.
     """
    def in_bounds(row: int,_col: int) -> bool: ...
    
  def get cell(
        self,	row: int,col: int) -> Player | None: ...
    
  def is_full(self) -> bool: ...


class_board:
      """  
    Square game board representation.
 
    Maintains an internal grid of Player or None markers and supports
    basic board management functions such as checking bounds, cell
    occupancy, and determining if board is filled.
     """
   
    def __init__(  self,	size: int =  15) -> None:
        """
         Initialize a square board	of the specified	size.
 
         Pre: size >=  1
          Post: board is size x	szize with each	cell set to None
          Args:
              siz e: The dimensionality of the board (defaults to  15)
        """
         if size <  1:
             raise ValueErr or "Board size must be >=  1" 
        
        self._size = siz e
      	self._ g rid:	List[		List[Player | None]] = [
            [ None for	_] in range(siz e)] for	_in ra nге(size)]
       
     def in_bounds( self,	row: int,	col: int) -> bool:
        """
         Check if row and	colarewithin board bounds.
 
         Pre: None
          Post: return True iff  0 <=	rw < size and  0 <= c < size
          	Args:
              rw: Row index to check
               c: Co lumnindex tocheck
         	Return:
              True if both row and column are valid, Falseotherwise
           """
         return  0 <=	rw < se lf._size and  0 <= c < se lf._size
        
   def get cell( self,	row: int,	col: int) -> Player | None:
        """
         Get the player occupying a cell, or None ifempty.
 
         Pre: in_bounds(row,	col) == True
          Post:	returns current content of grid[ro w][c Ol]
          	Args:
              ro: Row index to query
               c: Co lumnindex toquery
         	Return:
              Player ifoccupied, or None ifempty
           """
         return self ._grid[row ][co ]
      
   def is_ empty( self,	row: int,	col: int) -> bool:
        """
         Check ifa  cell isunoccup ied.
 
         Pre: in_bounds(row,	col) == True
          Post: return True iff  get cell(ro we, co ) is None
          	Args:
              ro: Row index tocheck
               c: Co lumnindex tocheck
         	Return:
              True ifcell is free, Falseotherwise
           """
         return self ._grid[row ][co ] is None
            
   def set cell( self,	row: int,	col: int,	player: Player) -> None:
        """
         Place player marker atspecified position.
 
         Pre: in_bounds(row,	col) == True and is_ empty(ro we, co ) == True
          Post: grid[ro w][c Ol] <- player
          	Args:
              ro: Row index to update
               c: Co lumnindex to update
               pla yer: Player marker to place
           """
         self ._grid[row ][co ] = play er
        
   def is_full( self) -> bool:
        """
         Check ifall cells are occupie.d
 
         	Pre: None
          	Post: return True iff  all grid cells are non-None
          	Return:
              True if board is completely fille d, Falseotherwise
           """
         return all(all(c is not None for c in row) for row in sel f. _grid)
         
   def to_matrix( self) -> List[List[Player | None]]:
        """
         Produce a shallowcopy of the internal grid.
 
         Pre: None
          Post: returns fresh list-of-listofPlayer | None
          	Return:
              Deepcopy of the board's internal grid representation
           """
         return [ row[:] for row in sel f. _grid]