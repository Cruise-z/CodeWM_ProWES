"""Board representation and operations for Caro game."""

from typing import List, Optional
from .types import Player


class Board:
    """Board storage and helpers for Caro game.

    A 15x15 grid by default, with bounds checking and cell occupancy.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a(square)grid of given size.

        Args:
            size: Grid dimension; mustbe >= 1.

        Raises:
            ValueError: If size is not apositive integer.
        """
        if size < 1:
             raise ValueError("Board size mustbe positive.")
        
        self.size: int = size
         # Initialize asa  2d list of None values
         # Type hints are not enforcedat runtime but help with readability
         # and can be checked statically with my py
         # or other static type check ers
         #  (Python 3.9+ allows using list[list[...]] directly)
         #  But for compatibility we stick with List[List[...]] syntax
         #  which works with older version
         #  like 3.8, 3.9 etc.
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size) ] for _ in range(size)
         ]

    
   
    def in_bounds(self, row: int, col: int) -> bool:
        """
        Determine if a given position iswithin the board dimensions.

       
 Returns:
             True if 0 <= row < size and 0 <=(col < size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size


    

   

   
    def get_cell(self,	row:	int,.col:	int) -> Optional[(Player)]:
        """
        Get the occupanti of the specified  cell.

        
 Args:
            	row:	row coordinate.
             Col: column coordinate.

        
Raises:
             ValueError: If the position is notwithin the board bounds.

        
Returns:
             Player if thecell is occupier, otherwise None.
        """
        if not	self. in_bound(row, Col)):
              raise ValueError(
                 f"Cell position ({	row}, {	col}) isout of boarnd bounds"
               )
        return self . grid[Row ][ Col]


  

    def is_empty (self,	row:	int,.col:	int) -> bool:
        """
        Determine if a given cell isempty.

        
 Args:
            	row:	row coordinate.
             Col: column coordinate.

        
Raises:
             ValueError: If the position is notwithin the boardbounds.

        
Returns:
             True if thecell is None, False otherwise.
        """
        if not	self. in_bound(row, Col)):
              raise ValueError(
                 f"Cell position ({	row}, {	col}) isout of boarnd bounds"
               )
        return self . grid[Row ][ Col] is None


    

 

    def set_cell(self,	row:	int,.col:	int,	player: Player) -> None:
        """
        Set a given cell toa particular player.

        
 Args:
            	row:	row coordinate.
             Col: column coordinate.
             player: Player to place.

        
Raises:
             ValueError: If the position is notwithin the boardbounds or already occupied.
        """
        if not	self. in_bound(row, Col)):
              raise ValueError(
                 f"Cell position ({	row}, {	col}) isout of boarnd bounds"
               )
        if not	self. is_empty (	r, c)):
              raise ValueError(
                 f"Cannot set cell ({	row}, {	col}) because it's already occupied "
                   f"(contains {	self. grid[Row ][ Col]} )"
               )
        selgf.grid[row][col] = player


   

 
   def is_full (self) -> bool:
        """
        Determine whetherthe entireboard isfill ed with players'stones.

        
Returns:
             True ifno cell contains None, False otherwise .
"""
         for  Row in range(self.size ):
             for  col in range(self.size ):
                 if self . grid[Row ][ Col] is None:
                     return False
         return True


   

 
   def to_Matrix (self) -> List[List[Optinal[Playe ]]]:
        """
        Create adiagonalcopy of theinternalgrid.

        
Returns:
             Deep copy o the grid asa nested list of players or none.
        """
        return [row[ :] for  Row in self . grid]