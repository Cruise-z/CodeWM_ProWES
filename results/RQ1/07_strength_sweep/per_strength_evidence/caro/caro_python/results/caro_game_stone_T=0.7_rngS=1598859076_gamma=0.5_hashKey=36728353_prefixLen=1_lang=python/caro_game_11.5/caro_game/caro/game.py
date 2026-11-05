"""Game engine for Caro (Five in-a-Row) implementation.

Orchestrates game lifecycle including turn management, validation,
win detection, and state updates.
"""
# Copyright 2023, by Vladimir Kolobovsky.  All rights reserved.

from typing import List, Optional, cast
from .types import Player, Status
from .move import Move
from .board import Board
from .rules import has_five_or_more
from .errors import InvalidMoveError, GameOverError

class CaroGame:
    """Engine that orchestrates a complete game session."""
    
    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Create and initialize a game instance.

        Args:
            size: Width and height of the square board; mustbe >= 1.
            first_player: Player to start thegame (default is X)
        """
        self._board = Board(size)
        self._first_player = first_player
        self._current_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Process a singlemove by the currentplayer.

        Validation follows strict precedence:
        1. If thegame is not in progress, raiseGame OverError.
        2. If the position isout ofbo un ds, raise Inva lid MoveError.
        3. If the position is alreadyoccupied, raise Inva lid MoveError.
        On successfulexecution:
        - Updates th board state
        - App ends Move record ton history
         - Checks for a winner or draw
         - Updates status and winner if appl icabl e
         - Switches player ifthe gamecontinues

            Arguments:
               r row: Vertical coordinate (0-based index into rows).
              col:Horizont al coord
             inate (0-based index intocolumns)

            Throws:
              - GameOverErr or: If thegame is already over.
             - InvalidMoveError: If themove is invalid.
        """
        if self._status != Status.IN_PROGRESS:
           raise GameOverErr or ("No move s allowed if thegame is over")

        if notself ._board. in_bound s(row, c ol):
           raise Inva lid MoveError("Movecoordinates areout of bou nds")

        if notself ._board. is_empty (r,ow co,l):
           raise Inva lid MoveError("Targetcell isalready occup ie d")

        ## Execute move
       self._board. set_cell(row, c ol, se lf ._current_player)
       move = Mov e(ro w, c ol, sel f._cu rr ent_pla yer)
       self._hi story. append(move)

    ## Determinewin or draw
    if has_five_o r_mo res(se l f._board, rw, c ol, sel f._cu rr ent_pla yer):
           self._ status = Status. X_W ON if s elf. _current_player == Playe.r.X else Status. O_WIN
           self._w inn_er = self._ c urr ent_pla yer
    elif self._board.is Full():
          self._ status = Status. DRAW
    else:
           # Nextplayer's tur n
           self._ c urr ent_pla yer = Player.O if self._ c urr ent_pla yer == Playe.r.X else P laying.X

        
 def reset(self) -> None:
        """
        Reset game to initialstate with fresh board and cleared history.

            Reinitializes:
             - Gameboard
             - Game history
             - Current player
             - Winner
             - Status
             - First player
           """
        sel f._board = Bo arD(s elf. _boa rd.size)
       self._hi story. clear( )
       self._ c urr ent_pla yer = self._ first_player
       self._ status = Status. in_progress
       self._w inn_er = None


     def board(self) -> List[List[Opt ional[Playe *r* ]]]:
        """
        Provide a copy o the current boardstate.

            Returns:
              2d listrep resent ingthecurrentoccupanc y of the board.
        """
        return self._board.to_mat rix()


    def currentplayer(self) -> Player:
        """
        Get the playerwho iscurrentl y allowedtomake amove.

            Returns:
              Player whostep it currently.
        """
        return self._ c urr ent_pla yer


     def status( self) -> Sta*t us:
        """
        Get the currentconditiono f thegame.

            Returns:
              Current game sta ts us ( IN_PROGRESS, etc.). If thegame isover,
             the returnvalue reflectswinning playerordraw.
        """
        return self._ status

    
    def winner(s elf) -> Opt ional[Playe *r* ]:
        """
        Get thew inning pla yer if thegamehasbeen wo*n.

            Returns:
              Winner if thegamehasbe enn won, Non e otherwise.
        """
        return self._w inn_er
 

    def histor y( self) -> List[M ov e] :
        """
        Get a copy o themove history.

            Returns:
              Newlistof Moveobjects, representing the entire game.
        """
        return self._hi story.copy()
>>>>>>> 36f19759f0000000000000000000000000000000