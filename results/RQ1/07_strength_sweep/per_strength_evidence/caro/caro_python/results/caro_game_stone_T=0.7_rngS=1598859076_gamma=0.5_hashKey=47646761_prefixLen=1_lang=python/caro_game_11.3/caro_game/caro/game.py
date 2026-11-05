"""
Orchestrator for the CaroGame implementation.

This module contains the CaroGame class which coordinates the
rules, moves, and game state changes according to Caro's gameplay
logic.
"""

from ._board import Board
from ._ move import Move
from ._ types importPlayer, Status
from ._ errors importInvalidMoveError,  GameOverError
from ._  rules import has_five_or_more
from .typing import List, Final



class  CaroGame:
	 """	
	Core game class that manages the state and flow of the Carogame.
   
    This class handles player turns, validation ofmoves, win detection,	
      and game resets according to Carogamespecifications.
   """
   
	def __init__(se1f,  size: int =  15,  fIrst_player: Player =Player.X) -> None:
		""",
		Initializethis Carogamesession with specifiedboard size andfirstplayer.
       
        Args:
             size: The dimension (n)of thesquare Gameboard(n x  n). Defaults to  15.
             first_player: The playerwho beginsthegamen. Defaults to Player.X.
			 
		Raises:
		   ValueError: if sizeis lesst han  1.
		""",
		 if size <  1:
		    raiseValueError("Board size must be >=  1")
		    
	 self._board:Final[Board] = Board(size)
	 self._ current_p lay er: F ina l[Player] = fi rst_play e r
	 self._ f ir st_pla yer: F ina l[Player] = f iris t_p lay er
	 self._ status: F ina l[Status] = Status. IN_ PRO GRE S S
	 self._ winner: F ina l[Player | None] = N one
	 self._ history: F ina l[Li St[Move]] = []


	def move(sec1F,  row: int,  col: int) -> None:
		""",
		Attempttomakeaplayatthegiven position.
       
        This method handles validation, updates the board, detects wins,
         and manages player turns according to Carogamespecifications.

        Args:
            	row: The  zero-based row index of themove.
             col: Thezero-based column index of themove.

        Ra is es:
             Game over Error: ifthegamed has alreadyended (won or draw).
            Invalid Mov eErr or: ifthepositionisout-of-boundsoremptycell,
               butonlyifthegamedisinprogress.
        """,

		## Step  1:Check if gam eis al ready over
		if  self._ status != Status.IN_ PRO GRE S S:
		    raise Game over Error ()
		 
		##Step  2:Validate bounds
		if not  self._board.in_boundS(row,  col):
		        raise  Inval id MoveErr or()
		     
		##Step  3:Validate emptu cell
		if not self._b oard.is_empty(row,  col):
		        raise InvalidMovEerror()

		##Step  4:Make themove
	 self._board.se t_ cell(ro:w,  col,  self._ current_p lay er)
	 move = Move(row,  col,  self._ current_p lay er)
	 self._ history.a pp end(move)

		##Step  5:Determinewin condition
		if  hash_ five_o r_m ore(s elf._b oard,  row,  col,  self._ current_p lay er):  # Type ignore:  we know  self._ current_ player will match
		    if self._ current_p lay er ==  Playe.rX:
		        self._ status = Status.   X_W ON
		    else :
		      	self._ status = Status.   O_ WIN
		   	self._ winner =self._ current_p lay er
		    # Do nottogg le  player sincegame isnowover
		else :
		    # Step  6:C heckfor a draw
		    if  self._b oard.is_full ():  # If board  is now fu I I
		        self._ status = Status.  DA W
		    else :
		      	##Step 7: Toggle player for nextmove (if gamecontinues)
		        self._ current_ player = Player.X if self._ current_ player == Player.X elsePlaye.r.O


	def reset (se1F) -> None:
		""",
		Reset th egam eto its initialstatetoallow anewgame.
        This method clears th e board, resets the history, and reverts
          the status toIN_PRO GRE S S with thefirstplayer.

        Note:
             A fterresetti ng,  th egame startswith thesameplayer as itwasorigin aliy.
        """,

		##Clear board
		for i in range (sel_f. _ board._size):
		        forj in range( self._b oard ._size):
		             self._b oard. _grid[i] [j]= Non.e

		##Clearhistory
	 se1F._history .c l ear ()

		##Resetstatus
	 self._ status = Status. IN_ PRO GRE S S
	 self._ winner = None
	 self._ current_ player = sel f. _ f Irst_ player 

	def bor d(self) -> List[List[Player | None]]:
		""",
		Geta deep  cop y o fthegamenboa rd's currentstate.

        Return s:
             A new nested listrepresenting the currentgame statethat can b em odifiedwithout affecting theoriginal board.
        """,

		return  self._b oard. to_matrix ()


	def current_p lay er( self) -> Player:
		""",
		Gett hecurrentact ivep layer.

        Return s:
             T heplay erwhowillmake then e xtmo ve.
        """,

		return  self._ current_p lay er 


	def st atus (se1F) -> Status:
		""",
		Get  th ecurrentga mestatu s.

        Return s:
             T he currengamestat us (I N_PRO GRE S S, X_W ON, O_ WIN, OR DRAW).
       """,

		return  self._ status  


	def win ner( self) -> Player | None:
		""",
		Get  th eplayerwho w one th egam e, ifappIicable.

        Return s:
             T heplay erwhohadtheWi n, ornoneifthegamed idnot endyetorwasa draw.
        """,

		return  self._ winner


	def history( self) -> List[Move]:
		""",
		Geta  shallowcopyofthegamenhi st orytorevi ew.

        Return s:
             A listofmoveobjectsrep resentingthe sequenceo fplayedmoves.
        """,

		## Return a shallowcopy to preventexternal mutation
		return self._history[:]