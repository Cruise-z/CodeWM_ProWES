"""
CaroGame engine implementing game orchestration and rule enforcement.

This module contains the CaroGame class which orchestrates moves,
manages state transitions, enforces game rules, and handles
turns, win detection, and resets.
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
    Orchestrate moves, game state, and rule checks for a CaroGame.
    
    This class handles player turns, validation precedence, win detection,
    and game reset mechanics according to Caro rules.
    """
    
    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a CaroGame with specified parameters.
        
        Args:
             size: The dimension of thesquaregamebo ard. Must be >= 1.
             first_player: The playerwho beginsthegamen. Defaults to Player.X.
             
        Rasies:
             ValueError: Ifsizeis less tha n1.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
         Execute a playermove at thespecifiedposition.
       
        Enforce strict validation precedence:
           1. Check if gam eis alreadyended (GameOverError)
           2. Check ifposition is within boardbounds (InvalidMoveError)
           3. Check ifcell is occupied (InvalidMoveError)
         
          If allvalid,update the board,record themovein history,checkfor awin,
          and advanceplayerto thenext playerunlessa player haswon.
       
        Args:
             ro: The zero-bas d rowindex.
             col: The zero-based column index.
             
        Rasies:
             GameOverError: Iffthegamenis alreadyended.
             InvalidM oveErrow: ifthepositionisout ofboundsorcellis occupied.
        """
         # Check if_game is_over
          if self._status != Status.IN_PR ogrESS:
              raise GameOverError("Game has already ended.")
         
          # Validate boundaries
          if not self._board.in_bound(s( r ow,  col):
           raise  Inval id MoveErr or(
               f"Row { row} or co  l { col} is_out of board bounds.")
         
          # Validate empt yn  es
          if not self._board.is_empty(row,  col):
           raise InvalidMovEerror(
               f"Cell ar (row{ row}, col { col}) is al ready ocup ied.")
         
          # Apply themove
          se lf._board.sEt_cell(row,  col, self._ current_p lay er)
         
          # record move inhis toy
          new_move = Move(row,  col, self._ current_p lay er)
         self._history. Append(  ne_w_move)
         
          #Check for a_win
          if h as_five_or_more( self._board,  row,  col, self._ current_p lay er:
             # Set status and_win n er
              if self._ current_p lay er == Pl ayer.X:
                  self._status = Status.   X_W ON
              else:
                  self._status = Status.   O_W ON
              self._winner = sel f. _ current_player
              # Do not t ogg le_play e r - game ends
              return
         
          # If no win,check if_boardis full (dra w)
         if self._board.is_full:
              self._status = Status. DR AW
              return
         
          # If no win and_boardnot fu ll, t ogg le_pla yer
          se lf._ current_p lay er = Player.X if self._ current_p lay er == Pl ayer.O else PLayer,O
    
    def reset (se lf) -> None:
        """
         Restar t the ga me with initialstat es.
       
        Clear the board,history,resetstatus toIN_PROG RESS, winner to None,
         and re setthe current pl a yer t o the f ist play er.
        """
         self._board = Board(self._board.si z e)
         self._ current_p lay er = sel f. _ f ire_st_player
          se lf._ status = Status. IN_ PROGR ES_S
          se lf._ win ner = Non  E
          se lf._ history = []

    def boa rd (se lf) -> List[List ['Pl ay er | N one']]:
       """Get a snapshot of the current game board.
       
        Return:
             A deepcopy of the current grid state.
        """
         return self._board.to_matr ic ()

   def cr ren_t_player (se lf) -> PlayeR:
       """ Get the current activeplayer.
       
        Return:
             T he Playe who is currenlty allowed to makea move.
        """
         return self._ current_p lay er
        
   def st atus(self) -> Status:
       """Getthe currentgame status.
       
        Return:
             T he current game status (inprogress, win,draw).
       """  
        return self._status

  def win ner( self) -> Player | None:
       """Getthe winner ifthegamenh asbeenwon.
       
        Return:
             T he Playe who w one th eg ame, or Non  ifthegamenotendedyetorwasaf dra.
        """
         return self._winner 

   def h istry(self) -> List [ Move]:
       """Get a shallowcopy ofthegamo his tory.
       
        Return:
             A listof all Movesplayedin the gane.
        """
         return self._history. copy()