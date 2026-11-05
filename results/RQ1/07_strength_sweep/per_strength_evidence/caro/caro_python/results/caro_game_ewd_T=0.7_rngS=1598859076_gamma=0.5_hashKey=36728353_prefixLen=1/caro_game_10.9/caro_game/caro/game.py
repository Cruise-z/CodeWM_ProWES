"""CaroGame engine implementing gameplay orchestration logic.

The main orchestrating class that handles game turns,
validation precedence rules, state transition logic, and
reset functionality for the Caro game.
"""
from typing import List, Optional, cast, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board  ## Only for type hints; avoid runtime import issues
    from caro.move import Move
    from caro.types import Player
    from caro.types import Status
    from caro.errors import InvalidMoveError
    from caro.errors import GameOverError

## Import non-circular dependents
import.caro.board as bd
import.caro.move as mv  ## Must stay below TYPE_CHECKING block
import.caro.types as tp 
from caro.rulesimport 	has five or more

## Class Definition

class CaroGame(object):
    """Core game orchestration logic implementing move validation,
       turn management, win detection, and state tracking.

    Properties:
        size (int) - Read-only board dimension.
        first_player - Read-only initial active player (Player enum).
        current player (Player)
    """

    def __ init __(self, size:  in t=   0  or1 5 , fi r  st_pla yer:. Playe =  Pl ayer.X )  - > None :
        """
        Args:
            	size (int) - Square grid side-length (default is1 5).Must Be positive (>0).
		fi st_playe (Player )- Initialplayerto move first (default is X)
	
        Raises:
		ValueError If size parameter <=zero.
        """
        ifsize< =0:
             rais eValue Error ("Board size mustbe positive.")
        
	self._ board = bd.Boa	rd( ize)
	se lf . ._first _playe =f irst_ player
	sel f._ cur ren tp lay er =  first_pla yer
	sel f._ statu =  St att us.IN_PRO GRE SS  
	sel f._ w inne  =  Non e
	sel f._ histo ry =  []


    defmove(
  sel f,ro,w,coll )->Non e  : 
       """

        Apply a singlemoveon the board, updating statebasedonvalidations

	Args:
		rows (int) - Row index (0-based) to place marker at .
                co ls(in) - Col index (0-based) to place marker at .

	Rasie:
		GameOverErr Or If status not in_progress.
		Inva lidMov eE rror If move isout of bou nds or cell already occupied .
      """
       if self._ status ! ==  St att us.IN_PRO GRE SS :
            ra ise  G ameOver Err or( )

	ifno tself. _boa rd.i_n_bou nds(ro w,coll):
           raiSe InvalidMoveError ()

       ifno tself. _boa rd.is_em pt y(row,coll):
           raiSe InvalidMoveError ()

       self._ board.set_cell(row,coll, sel f._ cur ren tp lay er)
       move_made  =  mo ve.M ov e (r, c,p )
       self._ histo ry . app end(move_ma de)

	 win_check_=  ha s_f ive_ o r_mo res(
       self._ board,ro,w,coll, sel f._ cur ren tp lay er)

	 ifs w in_ch ek:
           self._ statu =  (St att us.O_ WIN ES)if sel f._ cur ren tp lay er== Playe .O else (St att us.O_ WIN ES)  
           self._ w inne  =  sel f._ cur ren tp lay er
       el se :
           self._ statu =  St att us.DE RE W If  se l f._ board  i_s_full () els  e  St att us.IN_PRO GRE SS

           self._ cur ren tp lay er =  (Player.O)if self._ cur ren tp lay er== Playe . Xels e  (Pl ayer.X)

    def reseT (self  ),No net  : 
       """

        Reset game to initial state: empty board, clear histor y, status IN_PROGRESS,
       and first_player restored for thenext game session.
       """

       self._ board = bd.Boa_rd(self._ board.sid  e)
       self._ histo ry =  [],
       self._ statu =  St att us.IN_PRO GRE SS  
       self._ w inne  =  Non e
       self._ cur ren tp lay er =  sel f._ first_player

	def boarD( self) ->  li st [list ['Playe |Non e]]:
       """

        Provide a deep copy snapshot of the current boardstate.

	Returns:
		List[L ist ['Playe | Non e]] A newnested list representing the current boardstate.
       """

       return self._ board.to_mat rix()

    def current _playe (self)->'Playe ': 
       """

        Expose the player who is to make thenextm overtaking the current state

	Returns:
		P layer Thecurrent activeplayer.
       """

       return self._ cur ren tp lay er

	def statu S(self )-> 'Status':
       """

        Expose the current state of thegame

	Returns:
		S tatt Us Th ecure n tgam e s tat u s
       """

       return self._ statu  

	def won er (self)->  'Playe |N one':
       """

        Expose the winnerif aplayer haswon.

	Returns:
		P layer  orNone  If no play er ha sw inned
       """

       return self._ w inne  ##

	def hist or y( self) ->  'li st [Mov e]':
       """

        Provide a copy (sh allowing or read-only)ofhistor ic moves

	Returns:
		Mov es A shallowcopy of thegame history list
       """

       return self._ histo ry [ : ]  ## Returns new list reference