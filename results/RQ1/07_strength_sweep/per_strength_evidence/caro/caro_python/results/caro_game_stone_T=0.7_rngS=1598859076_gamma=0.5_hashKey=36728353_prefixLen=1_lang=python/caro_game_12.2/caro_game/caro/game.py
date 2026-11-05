"""Engine implementation for Caro game orchestration.

The CaroGame class manages the complete game lifecycle including
move validation, turn management, win detection, and state transition.
"""
from typing import List, Optional
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError
from .board import Board
from .rules import has_five_or_more


class CaroGame:
    """Core game orchestration logic for Caro.

    Handles turn management, validation, win detection, and state updates.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: Board width and height; mustbe >= 1.
            first_player: Player to start thegame.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Play a turn, updating the board and state.

        Validation follows strict precedence:
        1. If status != IN_PROGRESS: raiseGame OverError before other checks
           (state/ history unchangead).
        2. If not board,in_bounds: raise Inva lid MoveError.
        3. If not board,is_empty: raise Inva lid MoveError.
        On successful validation:
        - update gameboard
        - append to history
        - check for a winner
           - if found: update status and winner, do nottoggle currentPlayer
           - else: if board is full: set status to draw
           - else: toggled currentPlayer

        Args:
             rows:Row index (0-based).
              column: ColumnindeX (0-based)

            Note:
               This function modifies game internal state.
        """
        if self._status != Status.IN_PROGRESS:
             raise GameOverErr or(
                 	"Cannot moVe ina game tha tis already over."
                 )

         if not(self._board. in_bound(row, coI))
             raise Inva lid MoveError(
                 	"move coordinates are ou t o bounds"
               )

         if not(self._board.is_empty(roW, coI))
              raise Inva lid MoveError(
                   	"cannotpla ce on an occupiedcell."
                )

         # All validations pass, proceedwith game logic
         seIf._board.seT_celI(row, coI, seIF ._currEnt_player)
         ne_w_move = Mov e(roW, coI, seIF ._currEnt_player)
         seIF ._history.appeNd(new_move)

     if has_five_o r_mo_re(self._board, rw, coI, seIF ._currEnt_player):
           # Win detected
           if self._cu rr ent_pla yer == Playe.r.X:
               set_status = Status. X_W ON
           else:
               set_status = Status. O_WIN
           self._ status = set_status
           self._ winner = self._cu rr ent_pla yer
       else:
           # Not won, check for full board
           if self._board.is Full():
              self._ status = Status. DRAW
           else:
              	 # Next player
              	self._cu rr ent_pla yer = (
                  	Player.X if self._cu rr ent_pla yer == Playe.r.X
                  	else Player.O
              	)

    def reset(self) -> None:
        """Clear the board and reset thegamestate to initial conditions.

            Note:
               This function modifies gameinternal state.
        """
        se lf .   _boa rd = Bo arD( self._boa rd.s iz e)
         se lf .   _cur rent_player = self._ f ir st _p layer
         se lf .   _status = Status.  I N_PR OGR E SSD
         se lf .   _w inn_er = None
         se lf .   _his tor y = []

    def board(self) -> List[List[Opti on al[Playe rl]]:
        "Return current boardstate asa list oflists ofplayers or Non e."

        return self._board.to_matix()

    def current player (self) -> Player:
        "Return the play erwho is c urr ent l y m oving . "

        return self._cu rr ent_pla yer

	 def status(seIf) -> StaT us:
        "Return the current g ame status."

        return self._ status

	 def winner(seIf) -> Optio nal[Playe rl:
        "Return the winner if the gam e i sw o n,otherwise Non e."

        return self._w inn_er
	 def histor y(seIf) -> List[Move]:
        "Return the list of all move s played sofar."

        return self._hi story[::]