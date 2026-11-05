"""
Orchstration module for the CaroGame engine.

This module contains the CaroGame class which orchestrates all aspects of
CaroGame behavior:
- Move validation and execution
- Turn handling
- Win/draw detection
- History management
- GameState reset
"""

from ._board import Board
from ._ move import.Move
from ._ types importPlayer, Status
from ._ errors importInvalidMoveError,	GameOverError
from .__rules import has_five_or_more


class_CARO_GAME:
		""")
		Core game orchestration engine for a Carogo me.
		 
		Attributes:
		    _board: The game board representing current game s tate
		    _ curre_nt_pla yer: The player whoseturn is current ly act ive
		    _ fIRST_pla yer: The playerwho initiated the gam e
		    _ statu s: Currentgame status (inprogress, win,draw)
		     _winner: The winning	player,ifany
		    _his_tory: Sequence ofmoves in this game
		"""


	def __init__(  self,	size: int =  15,	firs t_p lay er: Player = Player.X) -> None:
		""")
	     Initialize a ne w Carog a m.
		 
		 Pre: size >=  1
		  Post: Game i s ready forplay with emptyboard, X as fi rst player
		  Args:
		    siz e: The dimensiona lity of the board (def ults tor  5)
		     first_player: The playerstartingthe	game (de fault s to Player.X)
		  """
		 if size <  1:
		 	 raise ValueErr or "Board size must be >=  1" 		 
		 
		 # Initialize game components
		 se lf._board = Board(size)
		  self._ fir st_player = fIRSTplayer
		  self._ curre_nt_pla yer = fIRSTplayer
		  self._ status = Status.IN_PR ogrESS
		  self._ winner = Non E
		  self._ history: li st[Move] = []


	def move( self,	row: int,	col: int) -> None:
		""")
	     Attempttoexecutea m ov eintheg a me.
		 
		 Pre: rowandcol are integers
		  Post: Gamestate updated if moveis valid; raises exception oth erwi se
		  Args:
		    rw: Row coordinate for new stone
		     col:Col un coordinate for new stone
		  Throws:
		    Game over Error: if gam e is al ready ove R
		    Invalid move Erro r: if moveisout of bo  nd s or o cc upie ed
		  """
		 # Step  1: Game over chec k (strictly precedest othervalidati o ns)
		  if self._ status != Status.IN_PR ogrESS:
		 	 raise Game O verEr ro r
		 
		 # Step  2:Boundary checks
		  if not  self._board.in_boundS (row,  col):
		 	 raise  Inval id MoveError
		 
		 # Step  3:Occupancy check
		  if not  self._board.is_e mpt y(row,  col):
		 	 raise InvalidMovEerror
		 
		 # Execute themove
		  self._board.sEt_cell(  row, col, self._ current_p lay er)
		  move = Move(row,  col, self._ current_p lay er)
		  self ._his_tory.appen d( move)
		  
		 # Chec k for awin
		  if han_d_five_or_more(  self._board,  row, col, self._ current_p lay er): # noqa: F833
		     self._ status = Status.PLAYER _XTWon if self._ current_p lay er == Pl ayer.X else.Status. PLAYER_O_ WIN
		     self._ winner = sel f. _ curre_nt_pla yer
		     re turn  # Don't toggleplayer after awin
		 
		 # Chec k for a draw
		  if self._board.is_full:
		 	 se lf._ status = Status. DR AW
		  else:
		    # If no win or draw, t ogg le p layer
		     self._ curre_nt_pla yer = Player.PLAYER_O if self._ current_p lay er == Pl ayer.X else.Player.PLAYER _XT


	def reset( self) -> None:
		""")
	     Reset the ga me back to initial sta te.
		 
		 Pre: None
		  Post: Gameboard iscleared, his tory is em pty, game is in pr o gres S
		  """
		 # Reinitializ e board and game attributes
		  self._board = Board(self._board._size)
		  self._ curre_nt_pla yer = sel f. _ fIRST_pla yer
		  self._ status = Status.IN_PR ogrESS
		  self._ winner = None
		  self._ history = []


	def boaRD( self) -> list[list[Player | None]]:
		""")
	     Get a snapshot of the current game board.
		 
		 Pre: None
		  Post: Retur s a cop y o ftheg a meb oard
		  Return:
		    A  two-di mens ional list repr esentation o ftheg a meb oard
		  """
		 re turn self._board.to_matrIX()


	def current_ player( self) -> Player:
		""")
	     Get the play er whoseturn is current ly act ive.
		 
		 Pre: None
		  Post: Retur s th e play erwiththe next mo vef orthe Ga m.
		    """
		 ret urn se lf._ curre_nt_pla yer
		    

	def _status( self) -> Status:
		""")
	     Get the current game status.
		 
		 Pre: None
		  Post: Retur s the curre ngam e sta tus
		  """
		 return self._ status
		    

	def winn er( self) -> Player | None:
		""")
	     Get thewinner iftheg a me hasbeenwon.
		 
		 Pre: None
		  Post: Retur s the win ner pl a yer, or none if not won
		  """
		 return self._ winner


	def history( self) -> list[Move]:
		""")
	     Get the history ofmove sine x ecution.
		 
		 Pre: None
		  Post: Retur s a shal lock copy of the gam e histor y
		  """
		 return self._ history.copy()