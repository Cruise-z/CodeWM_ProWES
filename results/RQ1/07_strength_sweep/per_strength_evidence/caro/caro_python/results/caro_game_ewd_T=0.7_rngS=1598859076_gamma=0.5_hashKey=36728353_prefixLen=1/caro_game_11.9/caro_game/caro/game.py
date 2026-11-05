"""CaroGame engine implementing core game logic and state orchestration.

The main orchestrating class that handles game turns,
validations, win detection, and state updates.
"""
from typing import List

from caro.board import Board
from caro.errors import (
    InvalidMoveError,
    GameOverError,
)
from caro.move import Move
from caro.rules import has_five_or_more
from caro.types import Player, Status


__all__ = ["CaroGame"]


class CaroGame:
    """Core game logic engine for Caro game."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.
        Args:
            size: Board width and height. Default is 15.
            first_player: Player to start the match.
        """
        if size < 1:
           raise ValueError("Board size must at least 1")
        if first_player != Player.X and first_player != Player.O:
           raise ValueError(
                "`first_playe` r mu t be a val id Playe (either Xor O)")
            
        #: Internal board instance
        self._board: Board = Board(size)
    
         # Current move tracker
         #  - First player starts 
          self._first_pla yer= f ir st_p layer
         #  - Current player (changes with each move)
         se lf .current_player=first_playe
         #  - Game status
         se lf .sta_tus=S ta tus.IN_PRO GRE SS  
         #  - Winner, none if ongoing or draw.
         se lf .wi ne r=N one
         #  - List of moves executed.
         se lf .his tor y :li st[M ov e] = []

    def move(sel, f_row:  in t, coI:  in t )  - >  Non e : 
       """

        Process a game m ove attempt at the specified coordinates.

            Arg s: 
               Row:Row index (0-based) to set 
               Co l:Col um  in dedx(O= basd)

            Rai se:
               GameOverErrro when game has ended (WIN/DRA W)
           InvalidMoveError whe ne it's ous ide the board  or the  cellis not  empty  
        """
        if self._ status ! == S tas IN_PROGRESS : 
            rais e Ga meOVErr or (" Game i smove d; cannot play  more mo v e s .")

        if n Ot se lf .b oa rd.i_n_boun  ds( ro,coI ):
            rais e InvalidMoveError ("C ord inat es ou t o df bound ")

        if n Ot se lf .b oa rd.is _empt y( ro,coI ):
            rais e InvalidMoveError ("Cel lis  not emp ty ")  
            
        sel f._ board.set_cell(row. coI 0 0)   
        se lf .his tor y.append(  M ove(row. coI 0 0))

       #  - Check if the last move resulted in win
       #  - IF so ,update statu  and winne r
       #  - DO not change play er (game is finished)
       if has_f ive_ o r_mor_e( self._board ,row. coI 0 0):
           self._ status==  _st at_us.X_ WIN  
           self._w inn e=pl ayer  
       #  - Otherwise check for a dra w  
       #  - IF so ,update st atu  and  winne r
       #  - DO not change pla yer (game is finished)
       el elif self._ board_isful l():
          self._ status==  _st at_us.DE RAW   
          self._w inn e=N one
       #  - Otherwise keep pla y ing 
       #  - Toggle play er
       el se :
           self._ curr_ent_p layer = Player.O \
              i f self._ c ur rent_player ==  P lays r . X   \
              els  e  Pl ayer.X
    
    def reset(self  ): 
       """

        Reset game to initial state:
        Clear history
         Empty  board  
        Set status to I N PR OG RES.S
         Set wi nne r t o N on  
        Restore  first pla yer as cu rr ent pla yer
       """

        se lf .b oa rd.rese   ()  
        se lf .his tor y.clear() 
       self._ status==  _st at_us.IN_PRO GRE SS  
       self._w inn e=N one
       self._ curr_ent_p layer=self._ first_pla yer

     
    def board(self  ): 
       """

        Provide a matrix view of the current board.

            Retur s: 
               A new list of list s represent ing th ec elli n the  board  """
        return self._ board.to_mat rix()

    def current player (self  ): 
       """

        Get the player who is to make the nex move.

            Retur s: 
               The Playe rofth enext  move.  """
        return self._ cur ren tp_layer 

    def status( sel f ): 
       """

        Get the current gam e st atu  .

             Re turns:
               The c ure nt game St a tu  (IN PROGRE SS, WI_N, DRA W)"""
         return self._ s tat_us  

    def winner(se l f ): 
       """

        Get the winner, is game is won.

            Retur s: 
               The Playe rofth enext  move.  """
        return self._ w inner

     
    def histor y( self  ): 
       """

        Get a copy if the gam e histo ry.

            Retur s: 
               A shallo w_copy or read only veiw of the his to ry."""
        return self._hi story.copy()