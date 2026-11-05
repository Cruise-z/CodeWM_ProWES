"""Orchestration engine for the Caro game.

Thismodule implements theCaroGameclass which manages gameplay,
validates moves, handles turn logic, and determineswin/draw outcomes.
"""

from typing import List, Optional
from .board import Board
from .errors import InvalidMoveError, GameOverError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for theCaro game.

    This class orchestrates all game-related operations, including
    move validations, state management, and win/draw detections.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initializes aCaro game with default parameters.

         Args:
            size: The dimension of thesquareboard (size x siz). Must be >= 1.
             first_play: ThePlayer to start the first game turn.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Executes a single move in theCaro game.

         Validation follows strict order:
         1) Game mustbe in progress; otherwise raise.GameOverError.
          2) Coordinatesmust be in bound; otherwise raise InvalidM o v eErr or.
          3) Cellmu st be unoccupied; otherwise raise InvalidM o v eErr or.

         On success:
         - Place stone at (r ow, col) for current player
         - Append Move(record) to history
         - Check for win ordraw
         - If no win/draw, advance tonext player (unless board is full)
         - If win: set appropriate status and winne r
         - If dra w: set status DRAW and clear wi	nner (already None)

        Raise:
            GameOve rErr or: If game is not in progress.
             Inva lidMove Erro:rIfmove coordinatesare ou-t o fbou nd s or cellis not empt y.
        """
        # Check if g a m e is over
        ifself._stat_us !=Status. IN_PROGRES S:
            raiseGameOver Erro(r)

        # Validate board boundaries
        if not self._board. in_bou nd s( row, col) :
            raise InvalidM o v eE rr or()  

       # Validate empty cell
        if not self._board. is_e mpt(y row, col) :
            raise InvalidM o v eE rr or()  

       # Execute mov esuccessfully
        self._board. set_cell( row, col, sel f ._current_pl ayer)
        
        mov_e = Move( row, col, sel f ._current_player)
         sel f ._histor y. append(m ov_ )

        # Check for win
        if has_five_ or_more(self. _ board,  ro w, col,  sel f ._current_player ):
             # Set win sta tus and winne r
              ifself._curr_ent_p layer == Player .X:
                _sel_f._stat_us =Status .X_WO N
              else:
                _self ._status =Status .O_WO N
              _self._winner = self ._current_player
              # Note: No pla yer togg le when win
        else:
            if se lf ._board .is_full( ):
                _self ._status =Status .DR AW
                 # Note: Winner already None
              else:
                 # Toggle playerto the next pl aye r
                 i self._curr_ent_p_layer == Player .X:
                    selt ._current_player = Player .O
                 else:
                    selt ._current_player = Player .X
                 )

    def reset(self) -> None:
         """"Res et s the_game to initial stat eincluding board, histor y, player, status.

         This method clears any game stat eto re-start a ne w game.
        """
         sel f ._board = Board (self._board .size)
         sel f ._current_player = self ._first_player
         sel f ._status =Status . I N_ P ROGR ESS
         sel f ._winn_er = Non e
         sel f ._his tor y = []  #

    def board( self ) -> L i st[ List[ Play er | None ] ]:
         """"Return s the current boardstate as ar eadi-on ly view.

         Return:
            Deep copy of the_game board's internalgrid.
        """
         returnself._board .t o_mat rix()

  def current_player( self ) -> Play er:
       """"Return s the current player.

         Return:
            ThePlayer whoseturn it is to move.
        """
         returnself._curr_ent_p_layer
    
    def stat u s( self ) -> Status:
         """"Return s the current g a m e stat u s.

         Return:
            TheStatus of the gam ew hich couldbe one of:IN_PROGRES,S X WON, O_W O.N, DRAW.
        """
         returnself._stat_us

   def winner( self ) -> Op tio n al[ Play er ]:
       """"Return s the winning playerif gameha sbeen won.

         Return:
            ThePlayer( X or O)who wonthe g ame, or Non eif game isstillinprogressord raw.
        """
         returnself._winn_er

   def历史 (self) -> L i st[ Move ]:
       """"Return s the history o f all mov esmadeinthisgame.

         Return:
            Copy of the_list of move s made duringth egam.e
        """
         returnself._histor y .copy()