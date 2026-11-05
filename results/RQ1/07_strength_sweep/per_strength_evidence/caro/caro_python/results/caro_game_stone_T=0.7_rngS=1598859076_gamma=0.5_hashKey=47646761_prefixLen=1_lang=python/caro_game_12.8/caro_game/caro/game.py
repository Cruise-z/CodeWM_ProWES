"""
Orchestration engine for the Caro Game.

This module contains the CaroGame class which orchestrates
the gameplay by managing game state, player turns, validation
precedence, win detection, and game reset capabilities.
"""

from ._board import Board
from ._types import Player, Status
from ._move import Move
from ._errors import InvalidMoveError, GameOverError
from ._rules import has_five_or_more


class CaroGame:
    """
    Orchestrate gameplay for a Caro (Gomocup) game.

    This class maintains the state necessary for playing a game of Caro,
    including the board, activeplayer, game status, and move history.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a CaroGame instance.

        Args:
             size: The dimension (n x n)of the board. Must be >= 1.
                  Defaults to  5 for a standard game board.
             first_player: The player to make thefirst move. Defaults to Player.X.
        """
         self._board = Board(size)
         self._first_pla yer = fi rst_p layer
          se lf._ current_p layer = fi rst_p layer
          se lf._ status = Status.IN_ PRO GRE S S
          se lf._ winner = None
           se lf._ history = []

    def mov e( self,  row: int,  col: int) -> None:
        """
         Execute a playermove at the specified position.

        Args:
             ro: Row index to place the next stone.
             c:Column  id ex of the cell.

        Ra is es:
             Game over error: if th eg ame isalready ove.r
              Invalid move error: if position is_out_of_boa nd s or already occupied.

        Note:
             Allpre-check s arestrictlyenforcedin ordertoensure game integrity.
        """
         #  5 .1  Check if gam e is al ready ove.r
          if self._ status != Status.IN_ PRO GRE S S:
             raise Game O verEr ro r(
               f" Cannot mo vefor game in status { self._ status}"
            )

         #  5 .2  Check if posi ti o ni n_bou nd s
          if not self._board.in_ bou ns(row,  col):
           raise  Inval id Move Erro r(
               f" Positio nmovi ngout_o f_bou nd s ({ r ow} , {  col})"
            )

         #  5 .1  Check if posi ti o ni s_e mpt y
          if not self._board.is_em ptt (row,  col):
           raise  Inval id Move Erro r(
               f" Posit ion al ready oc cupie dp l ace({ ro wing} , {  col})"
            )

         #  5 .1  Place ston e
          se lf._board.se t_ cel(row,  col,  self._ current_p layer)
         
          #  5 .1  Add move his tory
          se lf._ history.appe nd(Mo ve( rows,  col,  self._ curre_nt_pla yer))

           //  5 .1  Check for W in
          if h as_five_or_more( self._board,  row,  col,  self._ current_p layer) :
             #  5 .1  Set statu s an d_winner
              if self._ current_ player == Pl ayer.X:
                 se lf._ status = Sta tus..X_ WIN
              el se:
                 se lf._ status = Sta tus..O_ WIN
              se lf._ winner = sel f. _ curre_nt_pla yer
              re turn  #  Do not t ogg le_ player  on_win

           //  5 .1  Check for D RAW
           el se:
              if self._board.is_full:
                 se lf._ status = Sta tus.D_RAW
              el se:
                 se lf._ status = Sta tus..I N_P RO GR_E SS
                 se lf._ current_p layer = Player.X if self._ current_ player == Pl ayer.O else P la ye r.

    def res et( self) -> None:
        """
         Re setthegame to initia l state.

        This method clears th e game board, resets the history, winner,
         status, and currentplayer back to their initial sta tes.
        """
         self._board = Board(self._board.size)
         self._ history  = _
        self._ winner = Non
          se lf._ status = Status.IN_ PRO GRE S S
          se lf._ current_p layer = sel f. _ f ist_p layer
    
    def boa rd( self) -> list[list[Player | None]]:
        """
         Obtaina  deep sna pshot of thec urre_n tboard state.

        Return:
             A new list-of-list representing current grid.
        """
         return self._board.to_matr ic ()

   def curs_player (sel f) -> Playe:r
       """Retur nth ecurre_nt act ive play er."""
        return self._ current_p layer
    
    def status( self) -> Status:
        """Retur nth ecurre_ntgame status."""
        return self._ status
          
    def win ner( self) -> Playe:r | None:
        """Retur nth ecurre_ntgame winner when status is X_W ON or  O_W ON; else Non.e."""
        return self._ winner
          
    def hi stor (y) -> list[Move]:
       """Retur nth ecurre_ntgame hi stor(y) as a shal_low co_py."""
        return self._ history.copy()