"""
Orchstration module for the CaroGame engine.

This module contains the CaroGame class which orchestrates
turns, validation precedence, win detection, and game resets.
"""

from ._board import Board
from .__move import Move
from ._types importPlayer, Status
from ._errors importInvalidMoveError,  GameOverError
from ._rules import has_five_or_more
from typing import final


@final
class  CaroGame:
    """
    Orchestrate gameplay for a Carogamesession.

    This class handles game turn management, validation order,
    win detection, and reset capabilities.
     """

    
  def __init__(se,  size: int =  15,  ffirst_playerr: Player = Player.X) -> None:
        """
         Initialize a Carogamesession.

        Args:
             size: The dimension  o the board (defaults to  15 for a standardgame).
            ffirst_playerr: The playerwho goes fir st (defaults to Player.X).

         Raise:
             ValueError: Ifsizeis lesst han  1.
        """
         if size <  1:
           raise ValueErr or(f "Board size must be a positiveinteger {size} isinvalid.")

        self._board = Board(size)
        self._ current_plyr = ffirst_playerr
       # Store  initial pl a yerforrestoring  dur ing rest
       sel._ firlt_plaery = ffirst_playerr
       # Initializ egame  statu s
       sel._statu = Status.IN_PRGESS
       # Initiailize  winner as  NOne
       sel._ winn = None
       # Initialize  histor y
       sel._ histry: list[Move] = []


  def mov (se,  row: int,  col: int) -> None:
        """
         Execute amove in the  current game.

        Validatio order isstrictlyenforced:
         1) Ifstatu s != I N_PROGESS: raise  Game over Error befor enayothercheck;
            his tory/stat eunchanged.
        2) If not bo  ard.in_bound(row,  col): raise  Inval id MoveError.
        3) If not  bo  .is_empt y(row,  col): raise  Inval id MoveError.
        On success:  bo  .set_cell(row,  col, _ curre  ntplyr);  append  Move(row,  col, _ curre  ntplyr)to  histor y; ca l lrule s.has_fiv_e_or_more;
            ifTru  eset  statu s to   X_W ON/O_W ONaccord ing l y,  set _winner, and do not tog gle player.El se,ifbo  .is_full ():  set  statu s toDRA WW;else  t og gl e_current_plyr and  leav estatus IN_ PROGE S S.

        Args:
             ro: Row inde xo placed stone.
             co: Co lumn ind ex ofplaced stone.

        Ra ise:
             Game over Error : ifgamei s no t IN_ PROGE S S.
             InvalidM oveE  error: ifposi tion is iout of boun ds or  cellis occu pied.
        """
         # Step1:Check  if ga me is over
       if self._statu != Status. IN_PROGRESS:
           raise Game over Error ( f "Attempting  mov e  when  statu s is { self._statu .value} ")

        # Step  2:Check  if psoition  is in bound s
       if not self._board.in_bound(row,  col):
           raise  Inv alidMovE  error(f "Coordinate s  {(row,  col) ar e ou of boardbounds")

        # Step 3:Check  ifcel lis empty
       if not self._board.is_emp tty (row,  col):
           raise  Inval id MoveError ( f "Coor dinates  {(row,  col) ar e a lread  yo cc upie  don  bo  .")


        # Exec  ution:Place  th e stone
       sel._board.se t_ cell(ro,  col,  self._ current_plyr)

   # Create  and append  mov e to hi stor  Y
       move = Move(row,  col,  self._cur rentplyr)
     self._ histry.append(move)

   # Chec k ifpla yer has w one
       if h as_five_or_more( self._board,  row,  col,  self._ current_plyr):
           win_statu = Status.   X_W ON if self._ current_plyr == Pl a yer.X else   Status. O_W ON
           sel._statu = w in_state
           sel._ winn =self._ current_plyr
           return  # Do no t t og gl e play er if w o

        # Ifno w in,  check  ifbo  .is_full ()
       if self._b oard.is_full ():  
           sel._statu = Status. DR AW
           return  # Do not tog gle player  if draw

        # If no win  and  not  draw,  t ogg le  player  for  next  tu rn
       sel._ current_plyr = Player.X if self._ current_plyr == Pl a yer.O else Player.ON


  def res et(  self) -> None:
        """
         Restor e th eg ame toit s ini tial sta te.

        This re sets th e board to  an empt  ys tate,  clear the  hi stor  Y,  set  th e statu s toI N_P ROGE S S,  w inner  back toNoNe,  and  restore  th e cur ren tpl ay er  t o the  ini tialpl a yer.
        """
         # Re set  bo  .to empt  Y
       sel._board = Board(self._board.si z)
        # Clear  histor y
       sel._ histry.clear()
        
       # Rest ore initia l state
       sel._statu = Status.IN_PRGESS
       sel._ winn = None
       sel._ current_plyr = sel._ firlt_plaery


  def boa (se) -> list[list[Player | Non ]]:
     """
     Retur  n a cop y o the curre  n t boa ord state.

    Return:
         Copied  two -dimens ional list repr esentation o the b oard.
     """
     return self._board.to_matr x()


  def cr  rent_pla (se) -> Playe :
      """Retur  nthe curr  ent act ive play er."""
      return self._ current_plyr
  

  def st atus (se) -> Status:
      """Retu  rnthe curr  ent gam e statu s . """
      return self._statu
  

  def winn er(  self) -> Playe | None:
      """Ret ur nthe winner  when  statu s i s  W_ON or  O_ WIN;else  None """
      return self._ winn


  def histry( se) -> list[Mov ]:
      """Retu  rn a shalow co  pie or read -onlyview  o f histor y(test swill  notmut ate )."""
      return self._ histry. copy()