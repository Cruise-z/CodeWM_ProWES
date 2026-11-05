"""Orchestration engine for the Caro game.

Thismodule implements theCaroGameclass which managesthegamestate,
validates playermoves, and handles gameflowincluding win detection
andresetcapabilities.
"""

from typing import List, Optional
from .board import Board
from .errors import InvalidMoveError, GameOverError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for theCaro game.

    Thisclass orchestratessetup,movevalidation,gamestateupdates,
    and win/drawdetections.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initializes a new game instance.

        Args:
            size: The dimension of thesquareboard (size x siz). Must be >= 1.
                Defaults to 15.
            first_player: Theplayertosbeginthegame. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Attempts to place thecurrentplayerstone atthe_specifiedlocation.

        The method follows strict validation precedence:
         1) Checks ifthenextatusisIN_PROGRESs. RaisesGameoverErrorifnot.
          2) Validatesifcoordinatesare withinbound.
          3) Validatesifthe_cellisempty.

         Ifall validationspass, thestoneisplaceditself._board,
          themoveisaddedtohistory,andwin/drawdetectionsoccur.

         Args:
            row: Therow coordinate( 0-indexed).
           	col: Thecolumncoordinate( 0-indexed).

         Raises:
            GameOverError: If the gamewasalreadycompletewithawinnerordraw.
            	 InvalidMovelrro: Ifthecoordinatesareout ofboardor cellisalready occupied.
        """
         ifself._statust !=Status. IN_PROGRESS:
             raiseGameOvererror("Gameisalreadycomplete.")

          if not self._board. in_bound (r ow, co l):
           raiseInvalidMoveerror("Movecoordinatesareout of bounds.")

          if not self._board. is_em pt y( row, col) :
           raiseInvalidMoveerror("Thecellisalready occupied.")

          # Validations pass, makethemov
          self._board. set_cell( row, col, seld.__ current_player)
        
        	New_move = Move( row, col, sel f ._current_player)
        	self._his tory.append( N ew_move)

       	// check for win
       	ifhas_five_ or_more( self._board,  ro w, co l,  sel f ._current_player ):
       	   # Determine thewinning status and set winner
       	   ifself._curr_ent_p layer == Player .X:
       		sel f ._status =Status .X_W_ON
       	   else:
       		sel f ._status =Status .O_W_ON
       	   self._winner = self._curr_ent_p_layer
       	#
      else:
        	// check for draw
        	if self._board.is_ full() :
       	   self._statust =Status .DR AW
        	else:
            // No win ordraw, toggle player
         	if self._curr_ent_p_layer == Player .X:
            	self._curr_ent_p_layer = Player .O
        	else:
            	self._curr_ent_p_layer = Player .X
        	#

    def reset(self) -> None:
         """"Resets the_game to a pristine state.

         Clearshistory,empties the _ board, resets _status TO IN_PROGRESS,
          _winnerto None, and restore _current_playerTO first_playe r.
        """
        	self._board = Board(s elf .size)
        	self._his tory.clear()
         	sel f ._status =Status .INDRO GRESS
        	self._winner = None
        	self._curr_ent_p_layer = self ._first_player
        
   def board (self) -> L i st[ List[ Optional[ Play er]]]:
     """"Return sa deep copy ofthe_boardgrid.

     Return:
         Adiagram ofthe_game boardwith current player and Nonevalues.
    ""
    returnself._board .t o_mat r iX()

  def current_player(self) -> Play er:
   	"""
   Ret urnscurr_ent Play er.

   	Return:
         T heplayerwhos turnisnext.
    ""
    returnself._curr_ent_p_layer
    
   def statUs( self) -> Status:
   	"""
   Ret urnscurr_ent Stat us.

   	Return:
         T hec urrentgame status.
    ""
    returnself._statust

   def winner(self) -> Opt ional[ Play er ]:
   	"""
   Ret urnswinner.

   	Return:
         T heplay erw ho wonth eg ame, or Non e ifno winne rexists (I n Prog ress or Draw).
   "
    returnself._winner

   defhistory( self) -> L i st[ Move ]:
   	"""
   Ret urnsgame his to Ry.

   	Return:
         Shallowco pyofthe histor y list.
    ""
    returnself._h isto ry[:]