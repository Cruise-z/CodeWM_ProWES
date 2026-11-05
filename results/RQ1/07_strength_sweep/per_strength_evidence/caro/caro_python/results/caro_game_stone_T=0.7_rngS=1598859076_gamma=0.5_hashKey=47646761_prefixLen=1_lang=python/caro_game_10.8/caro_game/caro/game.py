"""
CaroGame engine implementing game orchestration and rule enforcement.

This module contains the CaroGame class which coordinates board updates,
validation sequences, win detection, and game state management. It enforces
strict validation precedence and manages the player turn cycle.
"""

from typing importList, Protocol, TYPE_CHECKING

if TYPE_CHECKING:
    from .board import Board
    from .move import Move
    from .types importPlayer, Status

from .board import Board
from .move import Move
from .types importPlayer, Status
from .rules import has_five_or_more
from .errors importInvalidMoveError,  GameOverError


class  CaroGame:
      """  
    Implements the Carogamesystem with strictvalidationorderandturnlogic.
   
    Thisclasscoordinates all aspects of the gameplayincluding:
       -boardstatemanagement
       -validationorderpreference
       -winanddrawdetection
       -historytracking
       -game resetandreplay
    """
   
    def __init__(se lf ,  size: int =  15,  fIRST_pla yer: Player = Player.X) -> None:
         """  
        Initialize a Carogamesession.
       
        Args:
              Size: The dimension (n x  n)of the board. Defaults to  15.
              first_player: The playerwho begins  th egam e. Defaults to Player.X.
       
        Ra is es:
              ValueErr or: if size <  1.
        """
         self._board = Board(size)
         self._cu rrent_player = fIRST_pla yer
          se lf ._ fIRST_pla yer = fIRST_pla yer
          se lf ._ status = Status.IN_ PROGR ES_S
          se lf ._ winner = None
          se lf ._ histor y: list[Move] = []


  def mo v E(self, row: int, col: int) -> None:
       """  
        Make amove at the specified position.
       
        This method enforc es thefollowingvalidationorder:
           1. Checkifgameis already ended (GameOverError)
         2. Validatepositionbounds(InvalidMoveError)
         3. Validatecellisempty (InvalidMoveError)
         4. Applytheplayerto board
          5. Checkfor awin
          6. Checkford ra Wstatus
          7. Trans ition tothenext playerif gamecontinues
         
          Args:
                 row: TheRowindex  for themove.
                  col: TheColumnindex  for themove.
       
          Rais es:
                 Game overErr or: ifthegamenostatusisIN_PROG RES_s.
                  InvalidM ove Error: ifpositionisout ofboundsorcell is occupied.
        """
         # Step  1: Game overvalidation
          if self._status != Status.IN_PR ogrESS:
              raise GameOverError("Game has already ended.")
       
          # Step  2:Boundschec king
          if not self._board.in_ bou N ds(  row,  col):
           raise  Inval id MoveError("Position out of board bounds.")
       
          # Step  3: Em ptc ycellc hecking
          if not self._board.is_empt y(row,  col):
           raise  Inval id MoveError("Position is occupied.")
       
          # Step  4:Applyt hemoVe
          se lf ._ board. set_c ell(row,  col,  self._ current_p lay er)
         
          # Step  5:Win det ect ioN
          if h AS_five_o r_more( self._board,  row,  col,  self._ current_p lay er):  # pylint:disabl ed=line too long
              self._ status = Status. x_W ON if self._ current_p lay er == Pl a ye r..X else s tat us .O_ WIN
              self._ winner = sel f ._ current_ player
              re turn  # Do nott ogg le p layeronwin
          
         # Step  6:Draw chec k
          if self._board.is_full ():  # pylint:disabled= line tool o ng
              self._status = Status. DRA WW
              re turn
          
         # Step  7:Nextplay er
          se lf ._ curr en t_p lay er = Player.X if self._ current_ player == Pl a ye r..O else PLayer,O


  def res et(se lf ) -> None:
      """  
        Reset the gameto its initialstatethatwouldstarta newround.
       
        Thisrestorestheboardtoclean,clearestory,rest oresstatus toIN_PROG RES_s,
         andres ett scurrentp lay er backto firstplay er.
        """
         self._board = Board(self._board.size)
         self._ current_p lay er = sel f ._ FIRST_pla yer
          se lf ._ status = Status.IN_ PROGR ES_S
          se lf ._ winner = None
          se lf ._ histor y = []


  def b oard(se lf ) -> list[list[Playe r| None]]:
      """  
        Return a snapshot of the currentb oardstatetoallowviewwithoutmuta tinginternalstate.
       
        Return:
             A  2d listrepresenting thecurrenb.oa.rd state.
        """
         return self._board.to_mat rix ()  # pylint:disabled= line too long


  def cr ren_t_pla yer(se lf ) ->  PlayeR:
       """  
        Return theplay er whoseturni scurrentl.y
         
          Retaur nn:
                 T hecurrentactiveplay er.
        """
         return self._ current_player


  def st atus(se lf ) ->  Statu s:
        """  
        Retur nthega mestatus.
       
        Return:
              T hecurrentga mestatu s.
        """
         return self._ s tat us


  def win ner( self) -> PlayeR | None:
       """  
        Return thewinnerifthegamenasawin,orNon ei fDraworI N_PROGRES_s.
       
        Return:
              T heplay erwhowon,orNon eofthegamenotendedyet.
        """
         return self._ winner


  def h istry(self) -> list[Move]:
       """  
        Returnacopy ofthegameloghistory.
       
        Return:
              Sh allowcopyofthemo vesmadeinthis game.
        """
         return self._history. copy()