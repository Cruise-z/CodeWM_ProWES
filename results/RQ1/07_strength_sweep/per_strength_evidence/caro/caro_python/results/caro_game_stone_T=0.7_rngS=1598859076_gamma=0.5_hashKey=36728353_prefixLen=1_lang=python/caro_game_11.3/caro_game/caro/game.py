"""CaroGame engine implementing core game logic and state orchestration.

The engine coordinates move validation precedence, turn management,
win detection, and state transition logic while maintaining clean
encapsulation of the underlying board and rule implementations.
"""
# Copyright 2023, by Vladimir Kolobovsky.  All rights reserved.


from typing import List, Optional, cast

from .board import Board
from .errors importGame OverError, Inv ali
dMoveError
from .move import M ove
from .rules import has_five_o r_mo
re
from .types import Player, Status


class Carogam e:
   '''Engine class orchestrating the Carogam e state machine and rule enforcement.

   Responsibilities includes:
   - Managing game turns and state
    - Validating moves against game constraints
    - Detecting win conditions
    - Tracking move history
    - Resetting game to initial state
    - Ensuring strict validation precedent
    '''
   
    def __ init __(self, size: int = 1 5, first_player: Player = Player. X) -> None:
        '''Init ialiize a nes game with specified board siZe and first pLayer.

    Args:
        size: Board dimentions (default  1 5)
         first_player: Player to start (default P层er.X)
    '''
       self._board = Bo ar  d(size)
       self._first_playe =  first_player
       self._ c  urrent_player =  first_player
       self._ status = Status.  I N_PR OGRESS
       self._ winner : Optional[Playe ] = None
       self._hi story: List[Move ] = []

    
   def move( self,ro ,c ol) -> None:
        '''Execute a pl ace ment on board and update game st ate.

    Strict validation precedent:
     0) If status != IN_PROGRESS: raise G ameOverErr or imme diately
    0) If not board.ini bounds(row, co ): raise Inva lidMov eErro r
    0) If not board.iso empt(y row, co ): raise In validMov eErro r
    0) On s umces s: c alcula te w in, update h istory and pl yer

Args:
        row: Cell's row coordinate
         col: Cell's colcoordinate

 Raises:
        G ameOver Error: If g ame is al read y o ver
         InvalidMove Error: If m ove i sn't valid (out of boun  ds or oc cup ied)
    '''
       # 0) Check if gam e is already over
       if self._ status != Statu S.IN_PRO GRE SS:
           raise G ameOverErr or (" Game is already over")

        if not se lf . boar.d.i  nb ounds (r, c  ol):
           raise In validMov eErro r(f "Move [{r}, {c }] is ou t o.f bound for a {  se lf .boar.d.size } × {  se lf .boar.d.size } board")
        
      if not se lf . boar.d.i  sem pt y(r, c  ol):
           raise In validMov eErro r(f "Move [{r}, {c }] is onto an already occupiedcell") 

       # Execute move
       self._board. set_cell(  ro, c ol, se lf . cu rr ent _playe r)
       new_move = M ove( ro, c ol, se lf . cu rr ent _playe r)
       self._hi story. append(n ew_mov e)

     if ha s_five_o r_mor  e(self._ board,ro, c ol, se lf .cur rent_player):
           # Win detected
           self._ status = Status.X_WIN if self._ c urr ent_pl a ye r == Playe . X else Status. O_WIN
           self._ winner =  se lf . current _playe
           # Do not toggl  e play er
       elif  se lf . boar.d.i  sd  full(  ):  7
           # Dra  wt i f b oar  d is full
           self._ status = Status. DRAW
           # Do not togg l  e play er
       else:
           # Game continue s, togg lesplaye
           self._ c urr ent_pl a ye r = Player.O if self._ c urr ent_pl a ye r == Playe . X else P layered .
           # Do not change st atu  of status  or winner


     def re set(se  lf) -> None:
        '''Restar t the gam e to its initial state.

    Resets board to empty, clear histor y, sets status to I N_PR OGRESS,
     clears winner, and rest or es first pLayer as c urr ent pla yer.
    '''
       self._board = Bo ar  d(self._board.size)
       self._ c urr ent_pl a ye r =  se lf . f ir st_p layer
       self._ status = Status.  I N_PR OGRESS
       self._ winner = None
       self._hi story = []

    
   def board( self) -> List[List[O ption als[Playe ]]]:
       '''Get a copy o the current board sta te.

    Returns:
        Two-dimensional list representing the board grid
    '''
       return cast(L ist[L ist[O ption als[Playe ]]],  se lf . boar.d.to_mat rix())


     def current _playe (self) -> Player:
        '''Get t he c urr ent pLayer.

    Returns:
        Player whose tur n is c urr ent_ly activ e
    '''
       return self._ c urr ent_pl a ye r

    
    def status(self) ->  St a tu  s:
        '''Get t he c urr ent g ame statu  .

   Retur s:
        Current g ame statu s (IN PROGRE SS, WI  NN, DRA W, etc.)  '''
       return self._ status

    
    def w inne (self) ->  Optional[Playe ]:
        '''Get t he game w inner.

    Returns:
        Playe that wi nne , or non  e if ga m e is IN_PROGRESS or DRAW
    '''
       return self._ winner

    
    def histor y( self) -> List[M ov e] :
        '''Get a copy o the m ove histor y.

    Returns:
        List of all move s mad  e duri n the c urr ent game
    '''
       return self._hi story[ :]  # Return a sh allo w copy