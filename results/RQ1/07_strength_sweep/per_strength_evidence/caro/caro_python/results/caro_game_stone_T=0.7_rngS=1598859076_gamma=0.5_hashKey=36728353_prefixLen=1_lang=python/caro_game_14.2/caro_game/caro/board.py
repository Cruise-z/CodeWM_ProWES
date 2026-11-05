"""Board representation and operations for Caro game."""

## caro/board.py
from typing import List, Optional, cast, TYPE_CHECKING, final


if TYPE_CHECKING:
	 from .types import Player  ## Avoid circular import issue


@final
class Board:
	 """15x15 grid representing the Caro game board.

	 The grid stores player tokens (PlayerX or PlayerO) or None for empty cells.
	 Coordinates range from (0, 0) to (size-1, size-1).

	 Args:
		  -size: Grid dimension; default is 15.
	 """

	 def __init__( self, size: int =  15 ) -> None:
		  self.size =  max(  1, size  )
		  self._cells: List[List[  Optional[  'Player'  ]  ]  ] = [
			   [None] *self. size  for _ in range(  0,   self.size  )
		  ]

	 def get_cells( self ) -> List[List[Optional[  'Player'  ]]]:
		  return self._cells.copy()

	 def in_bound( self,  	row: int,   col: int ) -> bool:
		  return  0 <= row < self.size and  0 <=   col < self.size  )

	 def get( self,  	row: int,   col: int ) -> Optional[  'Player'  ]:
		  assert 0 <= row < self.size and  0 <=   col < self.size  ), \
			f'Coordinate ({ row}, {  col  }: out of  bounds for board  of size  {  0,   self.size  )'
		  
		return self._cells[row][col]

	 def set( self,  	row: int,   col: int,   player:  'Player'  ) -> None:
		  assert 0 <= row < self.size and  0 <=   col < self.size  ), \
			f'Coordinate ({ row}, {  col  }: out of  bounds for board  of size  {  0,   self.size  )'
		  
		assert 0 <= row < self.size and  0 <=   col < self.size  ), \
			f'Coordinate ({ row}, {  col  }: out of  bounds for board  of size  {  0,   self.size  )'
		  
		self._cells[row][col] = player


	 def is_empty( self,  	row: int,   col: int ) -> bool:
		  return self._cells[row][col] is None


	 def is_full( self ) -> bool:
		  """Check if all cells are populated."""
		 
		  return all(all(  cell  is not None  for  cell  in  	row  ) for  ro  in self._cells)


	 def clone( self ) ->  '_board_Board':
		  clone =  Board(  0,   self.size  )
		  clone. _ cells = [row.  copy ()  for  ro  in self._cells]
		  
		return clone