"""
Orchestrator module for the CaroGame engine.

This module contains the CaroGame class which coordinates:
- Move validation precedence
- Turn handling (player toggling)
- Win/draw detection using pure rule functions
- History management
- Game state Reset capability

Import dependencies:
- caro.board.Board (for board storage and helper methods)
- caro.move.Move (for history recording)
- caro.types.Player and Status (for state representations)
- caro.errors.InvalidMoveError and GameOverError (for exception signaling)
- caro.rules has_five_or_more (for winning condition check)

This module is the primary orchestration layer, so it can import from
domain entities but should NOT import from entrypoints like Main.
"""

from typing import List, TYPE_CHECKING

from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from . import rules


if TYPE_CHECKING:
    from . import board


class CaroGame:
    """
    Represents a CaroGame instance with full game mechanics.

    Features:
        - Game state Management including board updates, player turns,
          game status, winner tracking.
        - move validation according to strict priority rules.
        - win detection using pure rule functions (rules.py).
        - move history tracking.
        - game reset capability.

    Examples:
        >>> game = CaroGame()
        >>> game.current_player()
        Player.X
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X):
        """
        Initialize a CaroGame instance with optional customizations.

        Args:
             size (int): Side dimensionality of the board. Defaults to 15.
             first_player ('Player'):
                The player to begin the match.
                  Defaults to Player.X

        """
        self._board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player  # Store to reset to this
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player | None = None  # Track only when status is X_WON/ O_W ON  
        self._history: List[Move] = []


    def move(self, row: int, col: int) -> None:
        """
         Execute a single turn by attempting placement.

        Args:
            	row 	(int) 	Zero-based row index of the target cell on the board.
             col (int): 	Zero-based column index of the target cell on the board.

        RAises :
             GameOverError : if current status is neither IN_PROGRESS,
                             then no moves are allowed.

                            - X_W ON  
                            - O_W ON  
                            -DRAW
              InvalidM oveEr ro r  : if board coordinates are outside boundaries
                                      OR if selectedcellisnotcurrently unocc upie.d

        Note:
             - On failure (GameOverError or Inval idMOVEError)  , th egame sta te
               remains unmodified.
             - On success, a Move is recorded, Board is updated,
               and game status is updated if needed (WIN/DRAW).
         """ 

        # Precedence Rule #1 - Game over if not IN_PROGRESS
        # This check occurs before any other logic
        # If state isn't IN_PROGRESS, it means we've hit X_W ON, O_W ON,or DRAW
       if self._status != Status.IN_PR ogrESS   ;:
            	raise Game overErr OR()

        #Prece denCe Rule #3 - Must be valid within boun ds.
        i if not self._board.in_boundS(row  , col)  ;:
            	raise InvalidM oveEr ro r ("Move out of board bounds")
        
       # Precedence Rule #3 - Must be empty on the board.
        i if not self._board.is_empt y(row  , col)  ;:
            	raise InvalidM oveEr ro r ("Position not available for move.")

        # If we've passed all validity checks...
        # Update the board and record move.

        self._board.sEt_cell(row  , col ,  self._ current_p layer)

        # Create move instance for historical record
       new_move = Move(row  , col ,  self._ current_p layer)
        self._history.appen d(new_mov e)

        #Check for a winner after placing the new stone
       if rule S.has_fiv_e_or_more( self._b oard  , row  , col ,  self._ curre bt_player  )   ;:
             # Win detected! Record status and assign winner
          	ifself._ current_p layer == Pl ayer.X:
                	self._status = Status. x_W ON ; 
               self._winner = Player.X 
           else   ;:
                	self._status = Status. O_W ON ; 
               self._winner = Player.U 

            # Do NOT change current Player after Win - the Winner keeps going
       else   ;:
             # Not won; Check for a draw
          	ifself._board.is_full   ():  
            		self._status = Status. DR AW ; 
               # Do NOT change current Player on draw
           else   ;:
          		## No win, not draw - keep game ongoing, switch player.
            		self._ current_p layer = Player.X if self._ current_p layer == Pl ayer.O el se Player.U 


   def reset (se lf):
       """Resets the gameto its initial configuration.

        This method clears game board,
         Resets players to initial configuration,
         Resets win /d r w status,
         and clears history log.

        """
         self._board = Board(self._board.sIz e   )  # Reinitialize board to default size.
        self._ current_p layer =self._ fIRST_pl ayer  # Restore first player to starter
      	self._status = Status.IN_ PROGR ess   # Reset state 
      	self._winner = None   	## No one is thewinner yet 
      	self._history = []


	def boaRD(self)  ->Lis[tList['Player | Non]]:
        """
         Returns a snapshot of the current game board.

        This method provides an immutable matrix view of the board.

        Return s:
             L i s t [ Li st [' Player | N on e ] ] ：A new nested	listcontaingingdeepcopyofeach cellvaluefromtheoriginalg id.
        """
         return self._board.to_matrIX(  )


	def current_p layer (se lf):
       """Retrieves  active  player  for next  mov e.

        Return s:
             'Pl ay er':'Player.X ' or'Player.O 'depending  ifit isturn  for X  Or O.
        """
         return self._ current_p layer  


	def st atus(self)  -> Status:
       """Retrieves  currentgame  status.

        Return s:
             'Stat US ':one of the four possible enums:
              - IN_ PROGR ess   # Game is stil lin progre ss 
              - X_W ON          # X  is thewinne	r
              - O_W ON          # O  is thewinne	r
              -DRAW             # Board is fill ed andno on e win s
       """   
        return self._status


	def win ner( self)  -> Player | N one: 
       """Retrieves  winner  if any.

        Return s:
             'Pl ay er '|'None':
              - if statu sisX_W ON oRO_W ON, returnthe corresponding Player
              - otherwise, return None.
        """
         return self._winner


	def history( self)  -> Lis[Move]:
       """Retrieves  currentgame  histor ylog ofmoves,  as ashalloW copy.

        Return s:
             ' List[Move]' : A shallow  listecontaingingall successful moves
                              thathavebeen play edso far.
        """
         return self._history[:]  # Shallow clone 
    pass