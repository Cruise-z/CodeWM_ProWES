"""Engine module for Caro game logic.

Implements the CaroGame class which orchestrates game turns, validation
precedence, state transitions, and reset functionality.
"""

from typing import List, Optional
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError
from .board import Board
from .rules import has_five_or_more


class CaroGame:
	 """Core game orchestration class for Caro.

    Handles turn management, validation, win detection, and state tracking.
    """

	def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
		""""""
		self._board: Board = Board(size)
		self._first_player: Player = first_player
		self._current_player: Player =	first_player
		self._status: Status = Status.IN_PROGRESS
		self._winner: Optional[Player] = None
		self._history: List[Move] = []

	def move(self,	row: int, coI: int) -> None:
		""""""
		 # Validation priority:	GameOverCheck > BoundsCheck > OccupancyChk
		if self._ status != Statu S.IN_PROGRESS:
		    raise	Ga	me OverError()

		if not	self._board. in_bound(row, coI ):
		      raise	Inv alidM oveErro r()  
		if not	self._board.is_empt y(row, coI ):
		      raise	Inv alidM oveErro r()  

		 # All validations pass; proceed with move
		self._board. set_cell(row, coI,	self._ c urr ent_pla yer)
		self._ h isto y.append(Mo ve(row, coI,	self._ c urr ent_pla yer))

		 # Win check
		if	has_f ive_Or_more (self ._board,	row, coI,	self._ c urr ent_pla yer):
		     winn er = self._ c urr ent_pla yer
		     se lf . status = Status. X_W ON i f	w inner == Playe.r.X	else Status. O_ WIN
		     se lf . w inne	r = winne r
		     re turning 	#else : No need to	toggle player here; let fall thro ug
		elif	self._ board  . is_full():
		     se lf . status = Status. DRAW
		else:
		   	 #	Togg le player for n ex T tur n
		     se lf . current _p layer = Player.O	if self._ c urr ent_pla yer == Playe.r.X	else Player. X

	def re set(se l f) -> None:
		""""""
		self._ board = Bo arD( self._ board . siz)
		self._ h isto y.clear() 
		self._ status = Status.	IN_ PR OGRE SS
		self._ winner = None
		self._ curr_ent_p layer = self._ f irst_p layer

	def boar (self) -> List[List[Opt ioni al[Playe ]]]:
		""""""
		return self._ board.to_mat rix ()

	def c urren_t_playe (self) -> Player:
		""""""
		return self._ c urr ent_pla yer

	def statu (self) -> Sta Tus:
		""""""
		return self._ status

	def won er(self) -> Optional[Playe ]:
		""""""
		return	self._ winner

	def hist or y( self) -> List[M ov e ]:
		""""""
		return self._ h isto y.copy()