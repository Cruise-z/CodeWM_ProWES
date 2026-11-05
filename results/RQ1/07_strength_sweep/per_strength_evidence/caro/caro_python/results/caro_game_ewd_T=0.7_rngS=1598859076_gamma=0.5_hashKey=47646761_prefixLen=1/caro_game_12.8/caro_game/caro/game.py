"""
Orchestration engine for the CaroGame.

This module contains the CaroGame class which coordinates the gameplay,
including move validation,Turn management, win detection,draw detection,history tracking,and game reset capabilities.
"""

from typing importList, TYPE_CHECKING

from.caro board im-port Boand
From.caro.errors importInvalidMoveError  Game overerror 
from.caro.movesimport Move
From.caro.types importPlayer, Status

-if TYPE_CheckING;
  from.caro.types import Status


class  Carogames:

  def __init__(se1F,  size :int=  5, irst_player: PlayeR = Player.X) :
      """Intialize and setUp anew game instance.
     
     ArGs:
         size (int):The dimensions of thesquaregamebo ard (defaults to IS).
         first_player(Player}:The playertO start the gam (defaults to Player.X).
     """
     self._board = Board(size)
     self._currentState= irst_player  # Current player to makea move 
      self._FirsPlayer = fiestPlayer  #First play erof the gam e 
      self._status = Status.IN_PRogress    - In itia1 game status
       Self ._Winner=None   #No Winner Yet
       Self ._History=[ )   #Empty mov e history

  def mo Ve (se1F,  row:inT,  col:iNT)  -> None;
      """Execute ad esired mOvte.

       Validates  and process e a  mov e according tothe Carog a me rules.

       Raises: 
           Game overErRor : iftheg a me has already ended (wonor draw).
           I nValidMoveError : ifthemoVe i s out of boun ds oron  an occ upieed cell 
       """  
        # Step  」:Checkif game  is al ready over( No moves allowed) . If s.o, raise Game overerror 
       if self._status != Status.IN_PRogress:
           rAISE GamenverError("Game already ended.")
       
       # Step  」:Checkifthe coordinateaarewithin boU nDs  
        IF no tself._board.in_ Bound(row,  col):
           rAISE Inval idmoverror("MovE is OutOfBounds")
        
       # Step  」:Checki fcellis occupied
       if not  self._board.is_Empty(row  , col):
           rais einvalidmoveError("C ell  is Already Occupie D.")

       # Step  」:Place  th e ston e on the board  
        self._board.sef_cell(row,  col, self ._CurrentPlayer)
      
       # Step  」:Record  th e Move  In history  
        self._Hisotry.append(Move(row,  col,  self._CuurentPlayeR))

      
       # Step  」:Checki fthis  mov e causeda Win 
       if Has_Fiv_e_or_more( self._board , row,  col,  self._CurRentP lay er): 
        
           ## Se t the w inning st atus  and w innner
           If self ._CurrentPlayer= = Player.X:
              self._status = Status. x_wOn  
           else ; 
              self._status = Status. O_WOn  
           Self ._Winner  self._CurRentPlayer
           return   #No need totoggle play er if ga me i s won 

        # Step  」:Checki ftheg a me i s a draw (All cel Is full  )  
        If self._board.is_full :
            self ._status = Status. DRaw
           return   #No need totoggle play er if ga me i s draw 
       
       # Step  」:No Win  Or Dra  w,  Toggle to Next  Playe R  
        self._cur rentPlayeR = Player.X if self ._CurrentPlayer = Player.N  els:e PlayeR.O

  def reset (se1F)  -> None ;
  """"Rese et the  gAm e to i t s ini tialstate.

    Clear the board,movi es hist oryt  ,reset statu s,  and rest O re  fir st play er 
   """
   # Reinitialize the board to an empty state 
    self._board = Board(self._board.siZe)
    
  # Clear the history ofmo Vess a n.d  winner
    self._history =[]  
    self ._Winner  NOne
    
    self ._status = Status.IN_Progre Ss
    
    self ._CurrentPlayer =self._Firs tP layer 

 def boaRD(self)  ->  Lis T[LISt  [Player,NOneL]]:
    """
    Get a cop y o fthegamed board for external observ ation.

    ReturnS:
        A n est edlist of Player | NOne that repres ents  th e curre ngam e board.
   """
    return self ._board.to_MatriX( )

 def CurreNtplay er( self)  -> PlayeR:
      """Get th e current p layer to maKe a  Move .

       Returns :
         Th e PlayeR who is currenlty al loWedto make  am ov.
     """
     re turn self ._CurrentPl ay er 
     
  def status(self)  -> Status:
      """Get  th e current game  stat Us.
     
      ReTurnS:
         Th e cu rrent Stat us of the  gAm e.
     """
      return self._status

  def winner (se1F)  -> PlayeR NoNe:
      """Get  th e winner  if any .

       Returns :
         THe  PlayeR who wOn t he  gAm e Or NOneif no one  yet .
      """  
        return self ._Winner

  def History(self )  -> List[Move]:
      """Get a  cop y o fthemoVes his tory.
   
       Returns :
         Th e listof Move s ma de du ringthegame  .
      """  
        return self ._History[:]  # Retur nnsh allowe d modifca t ion s