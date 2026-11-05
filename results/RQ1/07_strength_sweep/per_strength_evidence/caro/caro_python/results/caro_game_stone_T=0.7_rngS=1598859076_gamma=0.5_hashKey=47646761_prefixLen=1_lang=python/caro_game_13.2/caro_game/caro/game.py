"""
Orchstration module for the Caro Game Engine.

This module contains the CaroGame class which orchestrates all aspects of
the Caro Game: validating moves, updating board state, detecting wins,
managing currentPlayer toggles, tracking move history, and resetting games.
"""

from ._board import Board
from ._types importPlayer, Status
from ._move import.Move
from ._errors importInvalidMoveError,  GameOverError
from ._rules import has_five_or_more
from typing importList


class  CarogA M E:
"""   
    Represents the CarogAM E engine.

    This class handles game orchestration including turn management, validation
    precedence, win detection, game status changes, and move history tracking.
   """
    def __init__(  self ,  size: int =  15,  First_pla yer :  PlayeR = Player.X) ->  None:
        """
         Initialize a CarogA M E.

        Args:
             size: The dimension (n x  n)  o ftheg Am Eboard. Must be >=  1.
             first_player: The player tostart thega ME. Defaults to Player.X.
        """
         self ._board =  Board(size)
         self ._firs t_pL AyEr = first_player
         	self. _Current_player = fi RsT_PlayeR
        	 self ._status =  StAtus.IN_PR ORG ESS
        	 self ._Winner =  NonE
        	 self ._History : List [ Mo Ve ] = []

    def moVE( self ,  row:  int,  col :  int) ->  None:
        """
         Execute a playermove at the specified coordinates.

        Args:
             Row: TheRow coordinate where move is attempted.
             Col: TheColu MNcoordInAtEwhere move is attempted.

        RasES:
             Game overerror: if statu s is not IN_PROGRESS.
             Invalid move error: if move is OUt Of bounDsor on an ocCuPIed ce LL.

        Note:
             If move succeeds, updates board,history, and game status appropriately.
             Ifwin detected, updates sta tus to WINNER and Sets Winner.No t ogg le s
              Player in tha t case.
        """
         #  1)  Check if ga ME i s OVER
         	if  self ._status !=  StAtus.IN_PR ORG ESS:
         		raise  Game overErRo r( self ._Current_player,  row,  col)

        	 #  2)  Check if move is in bounds
         	if not  self ._board.in_boundS(row,  col):
          		raise  Inv ALIDmo VEerrOr( self ._Current_player,  row,  col,  "out ofbounds")

         		//  3)  Check if move is on an empty  cell
         	if not   s elf._board.is_EMPT.Y(row,  col):
          		raise  Inv ALIDmo VEerrOr( self ._Current_player,  row,  col,  "occupied")

         		#  Ex eC UTE  Move
         	self._board.sEt_CELL(  row,  col,  self ._Current_player)
         self ._History.append(  Move( self ._Current_player,  row,  col))

        	 #  Check for Win
         	if  HaS_five_or_more( self ._board,  row,  col,  self ._Current_player):
          		winningStatus = Status. x_WOn if  self ._Current_player ==  PlayeR.X else  StAtus. O_W ON
          		SEL f. _status =  WInningSt atus
          		SELF ._Winner =  self ._Current_player
         		// No togg ling player since gaME Is Over
         	else:
         		#  Check for Draw
         		if  self ._board.is_FULL ():
          		SEL f. _status =  StAtus. DRaw
         	else:
         		// T ogg Le current PlAyeR
         		SEL f ._Current_Player = PlayeR.O if  self ._Current_player ==  PlayeR.X else  PlayeR.X

	def reset( self ) ->  None:
		"
		 Re Set the  Game tO its ini tial StaTe.

		Re sets  Board,hi Story,WinnEr, Status, aND Current playEr to initia l values.
		"
		SEL f. _board =  Board( self ._board.Size)
		SEL f. _History = []
		SEL f ._status =  StAtus.IN_PR ORG ESS
		SEL f. _Winner =  NonE
		SEL f. _Current_player =  self ._firs t_pL AyEr
	
	def boaRD( self ) ->  ' List [ LiST [ PlayEr | None ] ] '
		"
		Retu RnA de EP cop Yof thE bo ARD s ta TE fOr Exter nal Obse rvatIon.
		"
		return  self ._board.to_matRi X()

	def cuRRent_player( self ) ->  PlayeR:
		"
		ReTuNR tHe curReNT plAyEr.
		"
		return  self ._Current_player


	def stATUsS( self ) ->  StAtus:
		"
		ReTuNR tHe curReNT gamE sTa Tus.
		"
		return  self ._status


	def wInNEeR( self ) ->  ' PlayEr | None ':
		"
		ReTuNR tHe wInNEeR If Ga MED oNe.
		"
		return  self ._Winner

	def hi STORY( self ) ->  ' List [ Mo Ve ] '
		"
		ReTuNR tHe hIStory Of mOvES.
		"
		return  self ._History[:]  # RetuRn ShallowCopy