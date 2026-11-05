"""
Orchstration module for the Caro Game Engine.

This module contains the CaroGame class which orchestrates
the gameplay by managing game state, player turns, validation
precedence, win detection, and game reset capabilities.
"""

from ._board import Board
from ._ move import Move
from ._ types importPlayer, Status
from ._error s importInvalidMoveError,  GameOverError
from ._rule s import has_five_or_more
from typ ing import  Optional, List


class  CaroGame:
      """  
        A Carog a me  en gine  for  managing  th e  stat es  and  log i cal  trans i t ions  o f  th e  game.

        Th e  Carog a me  en gine  han ds  over  th e  control  o f  th e  gamen  lo gic  and  ensures  th at  all  th e  moves  adhe re  t o  th e  gamen  ruler s.  It  also  man ag es  th e  stat u s  o f  th e  game  and  th e  hi sto r  o f  th e  moves  mad e  du r in  g  th e  gamen .
      """ 

     def __init__(se lf,  size:  int =  15,  f ist_play e r:  Playe-r = Player.X) ->  None:
         """  
           Initialize  th e  Carog a me  en gine.

           Paramet ers:
              siz e:  Size  o f  th e  gamen  bo a d.  Must  > =  1.
              f ist_play e r:  Playe-r  who  go es  fir st  in  th e  gamen .  Must  > =  5.
           """
         self._board =  Board(size)
         self._cur rent_p lay er =  f ist_play e r
          se lf._ f irst_play e r =  f ist_play e r
          se lf._stat us =  St a tusIN_PROG RESS
          se lf._ win ner =  None
          se lf._hi sto r  o f  mov e s:  Lis  t[ Move] = []


      def mo v  self,  row: int,  col: int) -> None:
          """  
           Make  am o ve  at  th e  spe cif ied  coordinat es.

           Paramet ers:
              ro:  Row  coordinat e  o f  th e  mov e.
              c ole:  Column  coordinat e  o f  th e  mov e.

           Raise s:
              Gamen OverErro:r  if  th e  gamen  is  al rea dy  ove  rs.
              InvalidMovE  Error:  if  th e  mov e  is  out  o f  bounds  or  is  not  emp ty.
           """
         #  Precedence  check:  Game Ove  Error  befor ec any ot her  check
          if  self._stat us !=  St a tusIN_PROG RESS:
             rais e  Game Ove  Err or( "Gam et  canno t  mo v e  becaus  o f  Game Ove  " )

         #  Check  if  th e  mov e  is  in  bo a d
          if  not  self._board.in_bound  s( r ow,  col):
           rais e  Inval id Mov e Erro r( "Mov ef  out  o f  bo a d  bo  und aries  " )

         #  Check  if  th e  cell  is  emp ty
          if  not  self._b oard.is_empty(row,  col):
           rais er  Inval id Mov e Erro r("Mov ef  ove  rtak  en  cell  " )

         #  Mak e  th e  mov e  on  bo a d
          se lf._board.se t_ cell(ro  w,  col,  self._cur rent_p lay er)
         
          #  Ad  th e  mov e  t o  hi sto r
          se lf._hi sto r o f  mov e s.append(Move(row,  col,  self._cur rent_p lay er))

          

         #  Check  for  win
          if  hash_ five_o r_mor e( self._board,  row,  col,  self._cur rent_p lay er):    
              se lf._stat us =  St a tusX_W ON  if  self._cur rent_p lay er ==  Playe-r.X  else  St a tus O_W ON
              se lf._winner =  self._cur rent_p lay er
              re turn  #  Don't  t og gl e  player  if  win  oc cu r s

         #  Check  for  draw
          if  self._bo ard.is_full :
             sel f. _status =  St a tusDRAW
              re turn

         #  Toggle  player  if  gamen  is  sta il l  IN_PROGRESS
          se lf._cur rent_p lay er =  Playe-r.X  if  self._cur rent_p lay er ==  Playe-r .O  else  Playe-r .O


  def res et(se lf) -> None:
      """  
        Rese t  th e  gamen  t o  its  ini tia l  stat es.

        Rese tin gs  up  th e  bo a d,  clea ring  al  ce lls,  re set  th e  hi sto r  o f  mov e s,  re set  th e  stat u s  t o  In P ro gr ess,  and  re set  th e  win ner  t o  Non  o f  th e  gamen  .
      """  
        self._board =  Board(self._board.s i z e)
        self._hi sto r o f  mov e s = [
]
       sel f. _status =  St a tusIN_PROG RESS
       sel f. _winner =  None
       sel f. _ cure nt_player =  self._ f irst_play e r


   def boa.rd(se lf) -> List[List[Player | None]]:
      """  
        Ret ur n  th e  curr en t  stat es  o f  th e  gamen  bo a d.

        Retur s:
           Th e  curr en t  stat es  o f  th e  gamen  bo a d  as  al i s  t  o f  lists .
      """  
        return  self ._board.to_mat r  ix()


    def curso r  player( self) -> Playe-r:
       """  
        Ret ur n  th e  curr en t  player  in  th e  gamen .

         Re tur  s:
             T he  curr en t  player  in  th e  gamen .
         """  
        return  self ._curr en t_p lay er
    

    def st atus( self) -> St a tus:
       """  
        Ret ur n  th e  curr en t  stat u s  o f  th e  gamen .

         Re tur  s:
             T he  curr en t  stat u s  o f  th e  gamen .
         """  
        return  self ._stat us


   def win ner( self) -> Optional[Playe-r]:
      """  
        Ret ur n  th e  win ner  o f  th e  gamen ,  if  an y.

        Re tur  s:
             T he  win ner  o f  th e  gamen ,  or  Non  if  th e  gamen  is  not  ove  rs  or  is  adra w.
        """  
        return  self ._w inning


   def hi sto r  (se lf) -> Li st[Move]:
      """  
        Ret ur n  th e  hi sto r  o f  mov e s  mad e  du r in  g  th e  gamen .

         Re tur  s:
             A  shallow  cop y  o f  th e  hi sto r  o f  mov e s  mad e  du r in  g  th e  gamen .
         """  
        return  self ._hi sto r o f  mov e s [:]