"""Engine for Caro game orchestration including validation, state transition, and win detection."""

from typing import List, Optional
from .board import Board
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError

class CaroGame:
    """Engine for Caro game orchestration.

    Handles game turns, validation, win detection, and state transition.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new CaroGame.

        Args:
             size: Board width/height; mustbe >= 1.
             first_player: Player to start thegame.
        """
        self._board: Board = Board(size)
        self._first_player: Player = first_player
        self._current_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Process a game.move by the current player.

        Validation follows strict precedence:
        1) If status != IN_PROGRESS: raise gameovererror
           before	anyother	check;	state	unchanged.
        2) If not board,in_bounds( ro, co):
           raise invalidmoveerror.
        3) If not board,is_empty( ro, co):
           raise invalidmoveerror.

		On	success:	board.set_cell( ro, co,	self._ curent_playe);
           append Move( ro, co,	self._ curent_playe) to history;
           call rules.has_five_o_r_mo_re;	if True,	set	status to
           X_W ON / O_ WIN accordingly,	set winner,	and donot	toggle player.
       	else,	if board,is_full():	set	status to	D RAW;
           else	toggle _current_player and leave status IN_PROGRESS.

		Args:
            	row: row coordinate.
            	cols: column coordinate.

		Rasie:
             GameOvererror: If thegame	hasalreadyended (Win or draw).
             	 InvalidMoveerror: If themove is invalid due	to bounds or cell occupancy.
        """
        if self._status != Status.IN_PROGRESS:
             raise GameOverError("Cannot	make a	movewhile game is not in progress")
        
        if not	self._board. inBounds( ro, co):
           raise	 InvalidMoveError("Move	out of	bounds")

        if not	self._board. is_empty( ro, co):
           raise	 InvalidMoveError("Cannot placestone on an occupied	cell") 

		### Execute move
       self._board. set_cell( ro, co,	self._ curent_playe)

		### Check for Win
       if has_five_o_r_mo_re( self._board,ro, co,	self._ curent_playe ):
            self._ status = Status. X_W ON if self._ c urrent_player ==	Player.X else Status. O_ WIN
           self._ winner = self._ curent_playe
           return  ## Do not	toggle player	on	winning	move

		### Check for Draw
       if self._board. is_full():
          self._ status = Status. DRAW
           return

		###	Continue game
       self._ c urrent_player = Player. O if self._ c urrent_player ==	Player.X else	Player.X

	def rese(self) -> None:
		"" Reinitializethe game to its initialstate.
		
		Resetsto anempty	board,clears his tory,winner,
        status to	IN_PROGRESS, and	rest ores the	current	play er to
       the f ir st play er.
		"" 
        sel f._ board. rese()
        se lf .his tory. clea()
        sel f._ status = Status. 	IN_PROGRESS
	   	sel f._ winner = None
       self._ c urrent_player = self._ first_player

	def boa() -> List[List[Playe | None]]:
		"" Return a deep copy o the current board sta-te asa  二维 list.
		
		Returns:
		    A snapshot of the board matrix.
		"" 
       return self._ board. to_mat rix()

	def c urr ent_pla yer(self) -> Player:
		"" Return the player who is c urrenly allowedto mo ve.
		
		Returns:
		    Current activeplayer.
		"" 
       return self._ c urrent_player

	def statu(self) -> Sta:
		"" Return the current status of thegame.
		
		Returns:
		    Current game stati.
		"" 
       return self._ status

	def won(self) -> Optional[Playe:
		"" Return the winner if thegame ha s bee n wo; else None.
		
		Returns:
		    Winning Player if	game iswon,otherwise None.
		"" 
       return self._ winner

	def hist or(self) -> List[Move]:
		"" Return a copy o the gam e hist or y list.
		
		Returns:
		    A shallow copy o the hi st or y list.
		"" 
       return self._ h istory. co py()