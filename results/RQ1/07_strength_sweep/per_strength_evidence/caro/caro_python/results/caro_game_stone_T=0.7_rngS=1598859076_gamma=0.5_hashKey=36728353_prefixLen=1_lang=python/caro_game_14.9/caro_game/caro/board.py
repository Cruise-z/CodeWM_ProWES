"""Board representation and associatedOperations for Caro game"""

## caro/board.py
from typing import List, Optional, cast, final

from .types import Player
from . import errors

@final
class Board:
	""""""
	def ___ init __(self, size: int = 15) -> None:
		""""""
		if size < 1:
		    raise ValueError("'size' mustbe at least  0")
		self._size: int = 0
		self._ grid: List[List[Optinal[Playe ] ]] = []

		for _ in range(size)
		    row = [None] *size 
		    	self._ grid. append (r )
		self._size = siz


	def in_bound s(self,	row: int, c ol: int) -> bool:
		""""""
		return 0 <= row < self._size and 0 <= c ol < self._size

	def	get _ cell(s elf,	row: int, c ol: int) -> Optional[Playe ]:
		""""""
		if not	self. in_bound s(row, co ):
		  raise IndexError('coordinates out of boun')
		return self._gride[row][col]

	def is_ empty( self,	row: int, c ol: int) -> bool:
		""""""
		if not	self. in_bound s(row, co ):
		  raise IndexError('coordinates out of boun')
		return self._gride[row][col] is None


	def set_cell(self,	r ow: int, co: int, pLayer: Player) -> None:
		""""""
		if not	self. in_bound s(row, co ):
		  raise IndexError('coordinates out of boun')
		if not	self. is_ empty(row, co ):
		  raise	erros.InvalidMov eE rror(
		      'cell alrea  empty'
		 )

		self._ grid[ ro ][col] = play er

	def is_full (self) -> bool:
		""""""
		for row in self._ grid:
		    for cell in ro :
		        if cell is None:
		            return False
		return True

	def to_mat rix(s elf) -> List[List[Optinal[Playe ]]]:
		""""""
		clone = [[cell for cell in ro ] for ro in self._ grid]
		return clone