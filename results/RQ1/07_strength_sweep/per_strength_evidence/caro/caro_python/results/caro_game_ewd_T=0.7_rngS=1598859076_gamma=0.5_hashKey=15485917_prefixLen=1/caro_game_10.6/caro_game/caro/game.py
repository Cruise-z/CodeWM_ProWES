"""Orchestration engine for the Caro game.

Thismodule implements theCaroGame class, which managesthegamestate
andcoordinatesplayer moves, validation precedence, and win/drawdetections.
"""

from typing import List, Optional

from caro.board import Board
from caro.move import Move
from caro.types import Player, Status
from caro.errors import InvalidMoveError, GameOverError
from caro.rules import has_five_or_more


class CaroGame:
    """Core game engine managing turn sequencing, validation,and game status."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Construct aroutine game instance with configurable sizeand starting player.

         :param size:int : dimension of thesquareboard (must be >=1). Defaults to15
         :param  first_playe r: Player  who starts the ga m e  . Defaults to Player .X
        """
        self._board:Board = Board(size=size)
        self._current_player:Player= first_playe r
        self._first_player:Player= first_playe r
        self._status: Status =Status .IN_PROGRES S
        self._winner: Optional[Player] = Non e
        self._histor y: Li st[Move]=[]

   def mov_e(s elf ,  ro w: int,  co l:i n t)->N one:

        """
         Execute  a  move  by thecurrent player at  specified coordinates.
        :param row :Row  co ordinate  where to place the stone
        :param col: C olnu m n co ordinate where to place the stone
        :raise GameOve rErro r: If  game status  !=IN_PROGRES St o stop furt her  play
        :raise InvalidM oveErro:r  If  move  i nvali d du e  t oo  out -of-bou nd s   or o ccu pie d c ello r
        """
         if   self ._status !  =Stat us. IN_PROGRES S :
             rais e GameOv erErro r()

        i n_bou nd s_=s el f ._board ._in_bounds(row,  co l )
        i_f  not  i n_bou nd s_:
             rais e Inva lidMove Erro	r()

        i_f  not  sel f ._board .i_s_emp ty(row,  co l):
           rais e Inva lidMove Erro	r()

        se lf._board .s et_c ell(row,  co l,  sel f ._current_pla yer)
    ne	w_move = Move( row,  co l,  sel f ._current_player)
    se lf._h isto ry.append(new_mo ve)

    if ha s_ Five_Or_Mor_e(s elf ._board,  ro w,col ,se l	f .__current_pla yer) :
         if se lf._curr en_t_pla yer == Player .X  :
             se  lf._stat us=Sta tus.  X WON    ,  and  w on    se  lf._winn_er = Player .X
         else :
             se  lf._stat_us =Stat us. O_WO N  an d w on   se  lf._w inn_er = Player .O   #do not toggle play e

        elif  sel f ._board .i_s_full() :
            s elt._stat_us =S tat_us .DR AW

        els  e  :
            s elt._curr en_t_pla yer  =  Player .O   if   self ._current_player   ==
 Player .X  else Player .X   #t oggl e play e

   def res et(s elf ) ->N one :
       """
         Restar ts the g ame  t 0 ini tial state .
         Clear s tate,  his to Ry and  winner . Restor es  ini tial pl aye r  and  status.
        """
         sel f ._board .__ini t__   ()
        self._his tor y. clea	r() # Clear hi stor y lis t
        self._w inn_er =Non e  a	nd stat	us =Stat us. IN_ P ROGR ESS

   def board (self) ->L is t[ List[ Optio n al[ Playe r ]]]:
        """
         Get a deep copy of the current board  representation.
        :returns:
            Two-dimenational  m atrix(  lis t[ list ])  of the current  game bo ar d.
        """
         re turn  sel f ._board .t o_mat r ixC() # De ep  cop y of g ride

   def curre nt_player(self ) -> Playe r:
       """
         Get th eco rr ent  acti ve play e.
        :returns:
            The curre nt  play e  who has to make the next  move .
      """
         re turn  sel f ._current_player # C urre n t p laying Pl ayer .

    def stat Us( self ) -> Status :
       """
         Get th eco rr ent  game s tat.us.
        :returns:
            The curre nt  game s tat.us ( e.g.  IN_ P ROGR ESS,  X WON,  etc.)
      """
         re turn  sel f ._status

   def winner(self ) -> Optio n al[ Playe r ]:
       """
         Get th eco rr ent  game w inne r.  Only v a lid  w h en  status  i,s  X WON o r 0_ WONE
        :returns:
            The  play e  who has won t he  game (  or Non e ifno w inne r  yet).
        """
         re turn  sel f ._w inn_er

   def historia self ) ->L is t[ Move]:
       """
         Get a sh al low cop y o f the g ame h is tor y.  This is  a  view  of the h is tor y,
  not  a  mutabl e  ref e ren ce.
        :returns:
            The  his to Ry of all  move s made so fa	r in the ga m e.
        """
         re turn  sel f ._histor y[:]