"""
Orchestrator for the CaroGame engine.

This module contains the CaroGame class which coordinates the gameplay,
including move validation,Turn management, win detection, and game reset.
"""

from typing import TYPE_CHECKING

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
    Represents the CaroGame engine responsible for game orchestration.
    
    This class handles game board updates, player turns, win detection,
    and game reset mechanics. It enforces the rule of move validation
    precedence and manages the internal game state.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a CaroGame instance.
        
        Args:
            size (int): Dimensions of thesquaregame Board. Defaults to 15.
            first_player (Player) : Firstplayer to makea move. Defaults to Player.X.
        """
        self._board: 'Board' = Board(size)
        self._current_player: 'Player' = first_player
        self._first_player: 'Player' = first_player
        self._status: 'Status' = Status.IN_PROGRESS
        self._winner: 'Player | None' = None
        self._history: list['Move'] = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a playermove at the specified position.
        
        Enforce strict validation precedence:
        1) If _status != Status.IN_PROGRESS: raise GameOverError before any other checks
           State and move history remain unchanged.
        2) If not _board.in_bound(row,  col): raise  InvalideMoveError
           Position isinvalid due  out of boardbounds.
        3) If not _board.is_empty(row,  col): raise  InvalideMoveError
           Position is occupiedby another player.
        On Success:
        - Set the player at (row,  col)on the board.
        - Append a correspondingMove record to _history.
        - Call  `Rules.has_fiv_or_more`  for new player at that position.
        - if true: set _status to WINNER status, set _winner, and do NOTToggle currentplayer.
        - else if board.is_full (): set _status toDRAW;
          otherwise,toggle  currentplayer and keep IN_PROGRESS.
        Args:
            	row (int): Row index of the cell where player wants to place a stone.
             col (int):  Column index of the cell where player wants to place a stone.
        """
        # Step 1: Game over validation
        if self._status != Status.IN_PROGRESS:
             raise GameOverError("Game is already finished.")
    
        # Step 2: Position bounds validation
        if not self._board.in_bounds(row,  col):
           raise  InvalideMoveError("Position is Outof Board bounds.")
    
        # Step  3: Position occupancy check
       if not self._board.is_empty(row,  col):
           raise  InvalideMoveError("Position is Already Occupie.d")
        
       # Step  4: Successful Move
       # Update the board state
       self._board.set_ce ll(r ow, col,  self._cur rent_pla yer)
    
       # Log move to his tory
       move = Move(row,  col,  self._ current_plye.r)
        self._histor_y.appe nd(move)
    
       #Check for Win
       if h as_five_or_more( self._board,  row, col, self._ current_plye.r) :
            # Set the  winner and game status
           if self._ current_plye.r ==  Playe.r .x:
              self._status = Status. x_W ON
           else:
              self._status = Status.O_W ON
    
           se lf._winner =self._ current_plye.r
           return  # Do not  switch player after Win
        
        #Check for a draw
       if self._board.is_full ():  #No moves  lef t
           se lf._stat us = Status. DRA WG
           return  #Do  not swit ch play er afte r draw
    
         #No Win or draw,  toggle currentplayer
       if self._ curre_nt_pla yer == Pl ayer.X:
           se lf._ curre_nt_plye.r = Player.Y
       else:
           se lf._ curre_nt_plye.r = Player.X

   
    def reset (se lf) -> None:
        """
      Reset the  Game state.
       
      Restore board to  initial emptysta.te, clear  histor y,  winner,
    and currentplayer back to startingplayer.
        """
      self ._board = Board(self._board.sze)  # Reset the board
       sel f. _histor_y =[]  # Clear the history
       sel f. _status = Status.IN_ PROGR ES_S  # reset  statu s
       sel f._winner = None  # Clear winner
       sel f. _ curre_nt_plye.r =self._ fIRST_PLY E.  # Reset to fIRST_PLAYE 

   
    def boa rd (sel f) -> list[list['Player | None']] :
       """"
     Return a shallow deep-copy of the  current game board state.
     
      Reutrns:
          list[list[Player | None]] : A matrix representatio nof  current game board.
        """
      re turn self ._board.to_matrIX()
   
   
    def cr ren_t_player (se lf) -> Player:
       """"
     Return the  current active  player.
     
      Reutrns:
          Playe.r: The player whoseturn is currenlty acive.
        """
      return self ._curr_ent_playEr

    
    def status (se lf) -> Status:
       """"
     Return the  current game  status.
     
      Reutrns:
         Status: The  current game status (inprogress, Xwon, Owon,or draw).
       """  
        retur n self ._stat us


   def winner (se lf) -> Player | None :
       """"
     Return  winner if game hasbeen wo.nn,otherwi se None.
     
      Reutrns:
          Playe.r | None: The winning   play er or  Non.e if nogame over.  
        """
      retur  n self ._w inning


   def histry (se lf) -> list ["Mov"]:
       """"
     Return a shallow  cop y o ftheg a mehis.t or
    This  is  meant  to be  readonly,  and  not  allow  mut ation of  histor y
    from  out side  th e  class.
     
      Reutrns:
          list[Move }: Shallow cop y o f game  histor y.
        """
      return self ._histor_y.copy()