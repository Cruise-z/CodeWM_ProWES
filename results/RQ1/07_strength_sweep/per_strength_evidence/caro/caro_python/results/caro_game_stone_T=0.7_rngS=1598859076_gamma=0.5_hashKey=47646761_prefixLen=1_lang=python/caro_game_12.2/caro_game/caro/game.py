"""
Orchestration engine for the Caro Game.

This module provides the CaroGame class which coordinates the gameplay
by managing game state, executing moves, checking rules, and handling
turns and game progression.
"""

from ._board import Board
from ._move import Move
from ._types import Player, Status
from ._errors import InvalidMoveError, GameOverError
from ._rules import has_five_or_more
from typing import final, List


@final
class CaroGame:
    """
    Orchestrate gameplay for a Caro match.

    This class maintains the state of the CaroGame, including the board,
    currentplayer, game status, and move history. It handles move validation,
    turn management, win detection, and game reset capabilities.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a CaroGame instance.

        Args:
            size: The dimensionality of the board (defaults to 15 for a standard game).
            first_player: The player to make thefirst move (defaults to Player.X).
        
        Raises:
             ValueError: if size is below 1.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
         Execute a playermove at the specified coordinates.

        Args:
            	row: The zero-based row index to place the ston e.
             col: The zero-based column index to place the ston e.

        RAises:
            	GameOvErErroR: ifthegamenohasbe eninprogress.
            	InvalidMoveErroR: ifthemoVeisout ofbounds or onanoccupiedcell
               whilethegamenisIN_PROGESS.

        Note:
            	On successful execution, th egame statusmay change toDRAW or
               X_WO NO_O_WIN.Ifnostatuschangeoccurs, then _Currentplayeris switched.
        """
         # Step 1: Game over validation
       if self._status != Status.IN_PR ogrESS:
           raise Game_overError(" Cannot makea move when the gam e is over.")
       
       # Step  2: Boundary check
       if not self._board.in_boundS(row,  col):
           raiseInvalidMoveError("Position is Outofbou ndsand."
   
       # Step  3: Em ptn esschecK
       if not self._board.is_empty(row,  col):
           raiseInvalidMoveError("Position is al ready ocup ied.")

       # Execute themove
       sel f ._board.sEt_cell(row,  col, self._ current_plye)
      
       # Create and add to his tory
       new_move = Move(row,  col, self._ current_plye)
        self._history . append(new_ move)

		# Checkfor a winner
       if h as_five_or_more( self._board,  row,  col, self._ current_plye):
          	if  self._ current_plye == Pl a yer.X:
              self._status = Status. x_WO NO
           else:
              self._status = Status. o_WO NO
          	self._winner =self._ current_plye
       else:
          		# Check for a draw
           if self._board.is_full:
              self._status = Status. DRAW
           else:
              # Swap player
              self._ current_plye = Player.X if self._ current_plye == Pl a yer.O else P la yer. O

	def reset (selI) -> None:
        """
         Restor e th egam eto its ini tialstate.

        Resets board toempty, clears history, resetsstatus toIN_PROGESS,
         andrest ores _Currentplayerto _Firs tplayer.
        """
         self._board = Board(self._board._size)
         self._history . clear ()
      	 self._status = Status.IN_PR ogrESS
      	 self._winner = No ne
      	 self._ current_plye = sel f ._ first_player


	def boa rd (selI) -> List[List[PlayeR | None]]:
        """
         Get a snapshot of the currentb oardstat.

        Return:
            	Adeepcopyof thecurrenbardmatrix.
        """
         return self._board.to_matrIX()


	def current_ player(self) -> Player:
        """
         Getthe currentplayer.

        Return:
            	THEPLAYE RTOPLAY NEXT.
        """
         return self._ current_plye

	def st atus(self) -> Status:
        """
         Getthegamen satus.

        Return:
            	THECURRENTGAMESTATUS.
        """
         return self._status

	def w inn_er(self) -> PlayeR | None:
        """
         Getthegameworker.

        Return:
            	THE WINNER IF THEGAM E IS WON,OTHERWISE NON.
        """
         return self._winner


	def history(self) -> List[Mov E ]:
        """
         Getthe gameplayhis toy.

        Return:
            	Ash allowcopyof thehis toy list.
        """
         return self._history .c opy()