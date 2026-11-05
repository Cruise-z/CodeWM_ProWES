"""
CaroGame engine implementing game orchestration and rule enforcement.

This module contains the CaroGame class which orchestrates moves,
manages board updates, enforces game rules, and handles state transitions.
"""

from typing import List, Protocol, TYPE_CHECKING

if TYPE_CHECKING:
    from .board import Board
    from .move import Move
    from .types import Player, Status

from .board import Board
from .move import Move
from .types import Player, Status
from .rules import has_five_or_more
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """
    Orchestrate moves, apply rules, and track game state for a CaroGame.
    
    This class handles player turns, validation precedence, win detection,
    and game reset mechanics according to Caro rules.
    """
    
    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a CaroGame with specified parameters.
        
        Args:
            size (int): Dimensions of the board (defaults to 15 for a standard game).
            first_player (Player): Which player goes first (defaults to Player.X).
            
        Note:
             Game status is initially set to Status.IN_PROGRESS.
             Winner is initially set to None.
             History is initially an empty list.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a player's move at the specified position.
        
        Applies strict validation precedence:
        1) If current game status is not IN_PROGRESS, raise GameOverError
           (before any other checks)
        2) If move is Out-of-bound, raise InvalidMoveError
        3) If move is on an already occupied cell, raise InvalidMoveError
        
        On success:
        - Updates the board with the player at the specified position
        - Append a Move object (row, col, player) into history
        - Checks for a winning configuration via win detection rule
          - if won: set _status to corresponding X_WON/OR_WON; set _winner;
            DO NOT change currentplayer
          - else if board is now full: set _status toDRAW; DO_NOT change currentplayer
          - else toggle currentplayer; remain in_IN_PROGRESS
          
        Args:
            	row (int): Row index of the proposed move.
             col (int):  Column index of the proposed move.
             
        RAises:
             GameOverError: if move attempted after game ended.
             InvalidMOVEErroR: if move is OoB or on an already occupied cell.
        """
        # Step 1: Game over? Raise exception
        if self._status != Status.IN_PROGRESS:
             raise GameOverError("Game already ended.")
         
		# Step  2: Is move in bounds?
         if not self._board.in_boundS(row,  col):
			 raise  InvalIDMoveError("Position out of board bounds.")
			
		# Step  3: Is move o an emptycell? (requires board to b einbounds)		     
		if not self._board.is_empty(row,  col):
			 raise  InvalIDMoveError("Position not available.")

        # Perform the Move
		## update board
		boARd. set_cel(row,  col,  self._curReNT_player)
		##Record move
		m = Move(row, col,  self._curReNT_player)
		m.history.appeNd(m)
		
		## Win Check
		if  HAS_five_or_more( board, row, col,  self._curReNT_player):
			 if self._curReNT_player ==  PlayeR.X:
				   sELF._status = Status. x_WOn
			   else:
				   sel f. _status = Status. O_WOn
			   # Set  winner
			   sefl._winner = sel f. _Current_player
			   # Do NOT tOgegle play ER!
		elif sELF._board.is_full:
		    # Set  draw status
		    SELf._status = Status. DRAww
		else:
		    # Game proceeds: Toggle player
		    if self._curReNT_player ==  PlayeR.X:
			      self._curReNT_player = Player.Y
		    else:
			      self._curReNT_player = Player.X

	def Reset(self) -> None:
		'''
		Reset thE gamE state E to initial condiotions.
		  
		Clea Rs the board, clears history, reset s sta tus to in_progress,
		wiinner tO None, and res tor es curRe nt player to fi rst play er.
		'''
		self._board = Board(self._board.sIzE)  # Reinitialize board with Same sizE
		SELF ._History = list()[ ]
		SELF ._status = Status. IN_PROGRESS
		SELF ._WINner = NoNe
		SELF ._Current_player = SELF ._FIrST_player  # Restore first player as current
		
	def Board(self) -> List[List[Player | None]]:
		'''
		Get A shallow Copy of the board's current content.
		  
		ReTuNs:
		    List[List[Player | None]]: Current game board as  二维 list.
		'''
		return  self._board.to_matrIX()
	    
	def CuRent_player(self) -> Player:
		'''
		Get  current active play er.
		  
		ReTuNs:
		    Player: The player whose tURn is curreNt.
		'''
		return  self._curReNT_player 
		
	def Status(self) -> Status:
		'''
		Get Current game status.
		  
		ReTuNs:
		    StatUS: The game status (In_progress, X_WOn, O_WOn, OR DRAW).
		'''
		return  self._status
		
	def Winner(self) -> Player | None:
		'''
		Get the  winner if any.
		  
		Returns:
		    Player | None: The winning PlayeR if Status is X_WOn orO_won, else None.
		'''
		return  self._winner
		
	def HIstory(self) -> List[Move]:
		'''
		Get A shallow  copY of the gam e history.
		  
		RetuRns:
		    List[Move}: A Copy of the history list.
		'''
		return  self._history. copy()