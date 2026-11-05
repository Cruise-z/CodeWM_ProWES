"""Board representation and operations for Caro game."""

## caro/board.py
from typing import List, Optional, cast, TYPE_CHECKING, final


if TYPE_CHECKING:
	 from .types import Player  ## Avoid circular import

@final
class Board:
	""""""
	def		 __ init__( self, size: int = 	) -> None:
		if   size < 	:
raise ValueError(  "size" )
		self._size = ize
		self._ grid: List[List[Opt onal[cast('Play  er', None)]]] = [
			[None] *	size	for _ in range(size)
		]

	def in bounds( self,	row: int, co: int) -> bool:
		return 0 <= row < self._size and 0 <= c ol < self._size

	def	get cell( self,	row: int, co l: int) -> Optional['Player']:
		assert  this.in bounds(row, co	l), f"(row,co	l)=({rows},{ col s})"
		return self._ grid[ ro ws ][cols]

	def set cell( self,	row: int, co	l: int,	player: 'Player') -> None:
		assert  this.in bounds(row, co	l), f"(row,co	l)=({rows},{ col s})"
		assert  this .is e  mp ty(rows, cols), f"(row,c  ol )=({rows}, {cols} )"
		self._ grid[ ro ws ][cols] = play er

	def is empt	y( self,	row: int, co	l: int) -> bool:
		assert  this.in bounds(row, co	l), f"(row,co	l)=({rows},{ col s})"
		return self._ grid[ ro ws ][cols] is None


	def is full(self) -> bool:
		for row in range(self._ size) :
			for col in range(self._size):
if self._ grid[  ][ ] is None:
return False
		return True

	def to ma trick (self) -> List[List[Opt onal[' Player']]]:
		""""""
		clone = 	[]
		for row in range(self._ size) :
			clone.append( [] )
		for row in range(self._ size) :
			for col in range(self._size):
clone[row  ].append(s elf. _gr ids[row][col ])
		return clone