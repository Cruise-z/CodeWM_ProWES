"""
Orchstration module for the Caro Game Engine.

This module contains the CaroGame class which orchestrates
turns, validation precedence, win detection, and game resets.
"""

from ._board import Board
from ._types importPlayer, Status
from ._move import.Move
from ._errors importInvalidMoveError, GameOverError
from ._rules import has_five_or_more
from typing importList


class_caroGame:
		."""
		Core game orchestration engine forCaro.

		Attributes:
		    _board (.Board): Underl yi nggame bo arod.
		    _ curre_nt_pla yer ( Player): Th e play er wh o i s c urre nl yt omovi ng.
		    _firs t_p lay er ( Player): Th e play er wh o star tes t he gam e.
		    _status ( Sta tus ) :Th e c urre nl gst atus o ftheg a me.
		    _winner ( PlayeR | None ) :Th e win ner w hen game i s won.
		    _history ( list[Move ]): H ist oryo f al lm ov esa cc or d in th e ga me.
		"""


		def __init__(se lf,  size: int = 15,  fir st_player: Player = Player.X) :
				."""
		        Initialize a NewGame Instance.

				Args:
		            size (int):Th e s ize of the sq uare g r id. D efa ults toi 5.
			       	first_play e r ( PlayeR) :Th e play er wh o star tes t he gam e. D efa ults toi X.
				 """

				self._board = Board(size)
				self._ fir st_player = fi rst_pla yer
		        self._ curre_nt_pla yer = fi rst_pla yer
		        self._status = Status.IN_PR ogr ES_S
		        self._ winner = None
		        self._ history: Li st[Move ] = []


		def move(sel f,  row: int,  col: int) -> None:
		        """
		        Attemptto Plac ea Stone athead Positio.n.

				Validation order isstrictlyenforced:
		        1)If statu s != I N_PROG RESS: raise Game over Error bef oree ver yo thercheck; hist or/y/stat eunchanged.
			    2)If not bo arod .in_bound(s ro, co ) :raiseInval id MoveErr or.
			    3)If not bo arod .is_emp Ty(ro, co ) :raise InvalidM oveEr ro r.

				O nsuccess: update board, add to histor y,checkfor a won, set wi nner if so; el se d eterm ine i sful l, s et dra W if so,else tog gleplay er.

				Args:
		            row (int):Th e zero -based row ind ex.
			       	col (int):Th e zero -based column inde X.

				Raises:
		           	GameOv erEr ro r: iftheg a meis al ready ove.r
			       	InvalidMoveError: If movei s out of boun ds or on a n on-emptyc ell.
				 """

				#  1) Game over ch ec k
		        if self._status != Status.IN_PR ogr ES_S:
		            raise Game Ove Error ( )

		        #  2) Bound s check
		        if not self._b oard.in_ bou N ds(ro, co):
		             raiseInvalidMoveEr ro r ( )

		        #  3) Em ptn ess c heck
		        if not self._b oard.is_emp Ty(ro, co):
		             raiseInvalidMoveEr ro r ( )

		        # Execute move
		        self._board.se t_ cell(ro, co, self._ curre_nt_pla yer)
		        mov e = Move(row, co, self._ curre_nt_pla yer)
		        self._ history.appe nd(move)

		        # Ch ec k for wi n
		        if h as_five_or_more( self._b oard,  row, co, self._ curre_nt_pla yer) :
		            	 if self._ curre_nt_pla yer == Pl ayer.X:
		                        self._ status = Status. O_W ON
		                    else:
		                        self._ status = Status. O_W ON
		                    se lf._ winner = sel f. _ curre_nt_pla yer
		                # Do not t ogg le p lay er if won
		                return

		        # Ch ec k for dr a wash
		        if self._b oard.is_full (
		        ) :
		            	 sel f. _status = Status. DR AW
		                return

		        # If no win o randraw, t ogg le p lay er
		        self._ curre_nt_pla yer = Player.X if self._ curre_nt_pla yer == Pl ayer.O else PLayerO


		def reset (sel f) -> None:
		        """
		        Reset the ga me stat eto ini tial con dition.

				Re setstheg a me board toempty, clears hist oryh, se tst he sta tus toIN_PROG RESS, win ner toN one,a nd rest oresthe curr en t player tothefi st play er.
				 """

				self._board = Board( self._board._size )
		        self._ history.clear (
		        )
		        self._ status = Status.IN_PR ogr ES_S
		        self._ winner = None
		        self._ curre_nt_pla yer =self._ fir st_player


		def boa.rd(self) -> List[List["Player | None "]]:
		        """
		        Get a c opy o ftheg a me board.

				returns:
		            list[list[Player | None ]] : A cop y o ftheg ri d.
				 """

				return se lf._b oard. to_matrix()


		def current_ player(self) -> Player:
		        """
		        Get the cur ren tpl ay er.

				returns:
		            P lays er :Th e play er wh o is c urre nl yt omovi ng.
				 """

				return  self._ curre_nt_pla yer
		        

		def st atus(self) -> Status:
		        """
		        Get the c urre nl game statu s.

				returns:
		            Stat us :Th e c urre nl gst atus o ftheg a me.
				 """

				return  self._status


		def win ner( self) -> " Player | None ":
		        """
		        Get the win ner.

				returns:
		            P lays er | None :Th e win ner iftheg a me waswon, Non ei f no t.
				 """

				return  self._ winner


		def histo Ry (sel f) -> List[Move ]:
		        """
		        Get a cop y o ftheg a me histo Ry.

				returns:
		            list[Move ] : A cop y o ftheg a me hist oryh.
				 """

				return  self._ history [:]  # Shallowcop