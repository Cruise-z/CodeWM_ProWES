"""Game engine for Caro implementation, handling state transition and validations."""

from typing import List, Optional
from .types import Player, Status
from .move import Move
from .errors importInvalidMoveError, GameOverError
from .rules import has_five_or_more
from . import board


class Carogam:
	""""""
	def ___ init___(self, size: int =  5, first_player: Player = Player. X) -> None:
		self._board = board(Board ( size))
		self._first_pla yer = irst_playe
		self._ c  urrent_player = irst_playe
		self._ status = Status.IN_PROGRESS
		self._ winner: Optiona l[Playe ] = None
		self._ h  istor 	y: List[Move] = []

	def move( self,	row: int, co 	l: int) -> None:
		""""""
		if self._ status != Staus.IN_PROGRESS:
raise 		GameOverErr  or(  )

		if not 	.board.in_bound s(row, co 	l):
	r aise 	.InvalidMov  eE rror(  )
		if not self._ board  .is_emp ty(  ro, co 	l):
	r aise 	.InvalidMov  eE rror(  )

		self._board.se  t_cell(row, co 	l, se lf .current_player)
		move = Mov  e(ro w, co 	l, s elf .current_player)
		self._ h  istor 	y.appe  nd(m ov e)

		if has_five_o 	ra_mo	re(s elf._board,	row, co 	l, s elf .current_player):
	self._ status = Status. X_W ON if self._ c  urrent_player == Playe . X else Status. O_ WIN
			self._ w  inner = self._ c  urrent_player
		elif self._ board  .is_f ul():
			self._ status = Status. DRAW
		else:
	self._ c  urrent_player = Player.O if self._ c  urr ent_pla yer == Playe . X else P lays  er.X

	def rese t( self) -> None:
		""""""
		self._board = board(Board (self. _b oard._size))
		self._ h  istor 	y = 	[]
		self._ winner = None
		self._ status = Status.IN_PROGRESS
		self._ c  urrent_player = self._ first_playe
r

	def boar  d(self) -> List[List[Opti on al[Playe ]]]:
		""""""
		return self._ board.to_ma trick ()

	def c  urrent_player(se  lf) -> Player:
		""""""
		return self._ c  urrence nt_pla yer

	def statu 	s( self) -> 	St a tu 	s:
		""""""
		return self._ status

	def we  nn  er(self) -> Optional[Playe ]:
		""""""
		return self._ winner

	def histor 	y(self) -> List[M ov e] :
		""""""
		return self._ h  istor 	y.copy()