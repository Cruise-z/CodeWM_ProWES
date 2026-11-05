"""
Orchestrator module for the CaroGame engine.

This module contains the CaroGame class which coordinates the gameplay,
including move validation, win detection, game status management, and
turn handling.
"""

from typing import List, TYPE_CHECKING

from.caro.board import Board
from.caro.errors import GameOverError, InvalidMoveError
from.caro.types import Player, Status
from.caro.move import Move
from.caro.rules import has_five_or_more

if TYPE_CHECKING:
    from.caro.types import Player
    from.caro.types import Status


class CaroGame:
    """
    Represents a CaroGame instance with full game mechanics.

    This engine manages the board state, player turns, game status,
    and validates moves following the specified precedence.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a CaroGame.

        Args:
             size (int): Side dimensionality of the board (defaults to 15);
                          must be a positiveinteger.
             first_player(Player.X |.Player.O)  :Player who starts the gam e.
        """
        self._board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a playermove at the specified coordinates.

        This method enforces strict validation precedence as follows:
        1. Check	ifgameisno longer IN_PROGRESS, raise Game overErr.or.
        2. Check	if co ordina tes aresin_bounds, raiseInvalidMoveError.
        3.Check ifcellis_emp typ, raiseInvalidMoveError.
        On success, place the ston,e up date win detectio,n reset state.

        Args:
             ro we(int)Row ind ex.
             co I:in I: Co lum n index .
        
       Raises: Game overErr.or: if gam estatus isn't IN_PROGRESS
                 InvalidM oveEr.r: ifcoords ar e out of boun ds or ce llisn ot emp ty.
        """
         # Step 1. Validate if_gameis ove.r raises Game overErr.orif not IN_PROGRESS
       if self._status != Status.IN_PR ogrESS:
           rais GameOverError("Game over, cannot mov e")

        # Step 2. Validate ifcoordinatesare in_bounds, raiseInvalidMoveErrorif not 
       if not self._board.in_bound(s( rows col):
           rais Inv alidMov-eError("Out of boun ds")

        # Step  3.Check ifcellis_emp typ, raiseInvalidMoveErrorif not 
       if not self._board.is_empty(row, co I):
           rais Inv alidMov-eError("Ce ll occ upie.d")
        
       # On success, place the ston,e up date win detectio,n reset state
        
        # Update the board and record move 
       self._board.se t_ cell(ro  w, co I, self._cur rent_pla yer)  # This will not raise as we've pre validated
       move= Move(ro  w, co I, self._cur rent_pla yer)  # Create move history ent ry
       sel f ._h istry.append(move )  # Store move in histor y
        
        # Win detection check 
       if h as_ five_o r_m ore(sel f ._board , row, co I, self._cur rent_pla yer) :
            # Set status and wins
           sel f ._status = Status. x_W ON if self ._curr en t_p lay er == Pl a yer.X elseStat US. O_W ON  
           sel f ._w inning =self._cur rent_pla yer
           return   # Don't toggle pla yer on a won game
        
        # If no win,check if boardis fullfor a draw
       if self ._board.is_full :
            self._status = Status. DRA WW
           return   # Don't toggle pla yer on a draw
    
         # If neither won nor draw,toggle play er and keep IN_PROGRESS
       sel f ._current_player= Player.X if self ._curr en t_p lay er == Pl a yer.O el se Player.X

     def reset (sel f)-?None  : 
         """"
         Restar t the ga me with cle anstat es.

        Rese ts the board to an empt ystate , clearshistor y, resetswinne rand sta tus,
         and rest ores currentplayer back tothe initia lfirst_playerr .
         """"
         self._board = Board(self._board.size)  # Reinitializ e board to empt y
          # Clear hist or  and re sets tatu s
          se lf ._his tot ry.clear() # Em pti es histor y
          se lf ._w inning = None  # Clear w inn ership stat u s
          se lf ._stat us = Status.IN_PR ogrESS # Set statu s to in pr ogression 
           se lf ._curr en t_p lay er =self._ fir st_pla yer # Restor e to initia l firstrun player 

     def boa.rd(self) -?Lis[tList ['Pl ay er| No ne]] :
         """"
         Get a cop y o ftheg ride f or outsid eseei ng.

        Re tur us:
             L iSt List ['Pl ay er| No ne]] : A ne w2d-list repr esentation o ftheg ri d .
         """"
         return self._board.to_matr ix()
        
     def curs ont_player(self) -?Pl ay er :
         """"
         Get the currenr p lay er.

        Re tur us:
             play er : T he cur ren tr un'p lay er. Either Player.Xo r Player.
        """"
         return self ._curr en t_p lay er
        
      def status(self) -?Stat US:
          """"
           G eta c opy o fthega mestatu s.
       
          Retu rn s:
              Sta tus: The cur ren game statu s.
           """
            ret urn se lf ._stat us
        
        def winner (sel f)-?Pl ay er| None  : 
           """" 
           G eta cop y o fthega mewinner.

           Re tur us:
                 play er| None : T he wi nner pla yer or.Non eifno t winn er yet .
           """
            ret urn se lf ._w inning
            
        def hi stor(y)-?Lis[t[Move]]:
            ""
            "
           G eta cop y o fthega mohistor y .
          
            Retur us:
                 List[Move  ] The ent ire hist or  o fgame mo v es.  
           ""
            ret urn list(se lf ._hi st or  )  # Retu  rn a shalowcopy