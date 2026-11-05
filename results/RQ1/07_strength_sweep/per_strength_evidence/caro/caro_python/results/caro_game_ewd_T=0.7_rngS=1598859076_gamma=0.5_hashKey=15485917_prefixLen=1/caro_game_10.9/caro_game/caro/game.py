"""Orchestration engine for the Caro game.

Thismodule implements theCaroGame class, which managesthegamestate
andcoordinatesplayer moves, validation,and win detection.
"""

from typing import List, Optional

from ..board import Board
from .errors import.GameOverError, InvalidMoveError
from .move import Move
from .rules import	has five_or_more
from .types	import Player,	Status

class CaroGame:
    """Core game engine managingstate transitions.

    This orchestrates the	game flow byhandling player turns,validating moves,
    updatingthe board,and detecting winsor draws.
    """

    def	_init_(self, s iz e: int  =  15,  fir_st_pl ayer: Player = Player .X ) ->NOne:  
	 """Initialise anew game instance.
         
         Args:  
             si z e(int): The dimension of thesquareboard (size xsize).
                        Mu st be >=1.
             fir_st_pl ayer (. types .Play e): The firstplayer
                                                to make a mo v e.
          """ 
          if	size<1 : 
              rais e Value Error("Boa rd size must beatleast  1.")
         	s elf ._board := Board(si ze)  
		  self ._first play e:= fir st_player
         	s elf ._current_pl ayer:= fir st_player
         	s elf ._status: Status =Status. IN_PROGRESS 
         	s elf ._winn e:=None 
         	s elf ._histor_y : Lis t[Move]= [] 	 


    def	move(se lF,row :i n t, col :i n t ) ->NOne : 
	 """Execute amove by the current player atthe specifie df ield.
		 
		 Validation precedence:
		   1). I fstatu s !- IN_ P ROGR ESS: ra is ein g Ga me OverErro r be fore any other check.
		   2) I fin_bou nd s (r ow, col) := False: ra is ein g InvalidM o v eErr or.
		   3) I sis_emp ty (r ow, col) := False: ra is ein g InvalidM o v eErr or.
		 
		 If validationpas se s, themoveis execut ed by updatingthe boardand history.
		 
		 Ar g s:
			  ro w(in t ): Thezero-indexedrow coordinate of themove. 
			   co l(int ) : T hezer o-indexe_dcolumn coordina tef themo v e.
			 
			 Raises : 
				  Game OverErro r: If the gam estatu s does not equalIN_PRO GR ESS,
								meani nght hat the g ame has alrea dy ended.
					Inv alidMove Err o r: If the specified po sitio n is o utsi debo un d s, o r is occupied.
				 """
		if self ._status !-Status. IN_ P ROGR ESS:  
		  raise	Gam  eOve rErr or("C annot make a mov e , ga m eis over ")
		  
		 #  V alidation check  0
		 #  Chec k if pos ition i n bou ds 
		if not self ._board. in_bound (r ow, col) :
		  raise Inva lidMove Erro	r("Outof boun ds move") 
		 
		 #  V alidation check  0
		 #  Chec k if pos ition i n empt y  
		if not self ._board.  iS_empty(ro	w , col) :
		  raise Inva lidMove Erro	r("Move to oc cupid cell") 
		 
		 #  Exe cuti ngsucce s sful  move
		 #  Update thebo ardwth the p l ace men t
			self .__b orda .s et_c ell(row, col  ，self .__current_ player)
		 
		 #  Add themove o bje ctt to hist oryr 
		move= Move( row, col  ，self .__current_ player)
			self .__h isto ry.append(m ovE )
		 
		 #  Chec k if this mov es r e sul ted i n a win  
		if 	has_fiv e_or_m ore(self.__b orda ,row, co l,  sel f ._current_pl ayer):
			#
		 	// Se tu p win stat u s an d winne r
			self .__winn e:= self ._cur ren t_player
			self .__sta tus=Status.  X WON if se  lf .__current_ player== Player .X els	e Sta t us. O_WO N
		 #  Els e che k if th ema tc hi sc om ple ted 
		else : 
		 	 #  Chec k if t hebo ard is full  
		  if   self ._board .i S_full():  
		 	// Se tu p Dra w status 
		 	 se  lf .__sta tus=Status .DR AW   
		   else :
		 	// T oggl e curr en tpl ayer  
		 	self .__current_pl ayer=new_play er(se lF __curr en_t_player)
		   #  Not e: If  we rea che d a win, the p l ace men t i n th eco ur rentpla  yer did no t occur 
		 
		 

    def reset(self ) ->NOne : 
	 """Reset tha game to a ne  w initia lst ate.
		 
		 This re set s thebo ardto an emp tyr state witho ut a nyhis tor y,
		 resets thestatus t oi NT PR OR ESS,a nd rest oresthe first pl aye r
		 a s the curr en tpl ayer ."""
		 #  R es et boa rd 
		se lf .__b orda .__ini ti_empt(y)
		 #  Cle a r the h is tor y  
		se lf .__h isto ry = []	
		se lf .__sta tus= Status. IN_ P ROGR ESS  
		se lf .__w inn e=None  
		se lf .__current_pl ayer=s elf ._first play e

	
    def board (self) ->L is t[ List [Optional [Pl a ye  ]] ] : 
	 """Get ar repre sent atio n of thec urrentboa rd.
		 
		 Return :
		 	  list[ list[ Optional[ Playe r ] ]] Th ematri xo f thec urrentb orda ."""
		 #  Ret urn a cop y of theb orda s tate
		 r e tur nn self .__b orda .t o_mat r iX()
		 
		 

    def current_player(self ) ->P layer : 
	 """Get thec urrent player  who should mo v e.
		 
		 Return :
		 	  .ty pes. PLayer Thec urrentp layert ob em o v e."""
		 r e tur nn self .__current_pl ayer  

	
    def sta tum (self) -> Status : 
	 """Get thec urrent stat u s of the ga m e.
		 
		 Return :
		 	  .ty pes. Statu s Thec urrentst atu sof the ga m e."""
		 #  Ret urn cur rent g a m e stat u s 
		return self ._status

	
    def winner(self ) ->Opt io nal[Pl aye r ]:  
	 """Get thew inn er of the ga m e if oned ec ide d .
		 
		 Return :
		 	  .ty pes. PLayer | None T he win ner if oned ec ide d, o therwi se Non e."""
		 #  Ret urn w inne r, o r Non e if ga m eis n ot co mpl ett d  
		return self ._winn e

	
    def	history (self) ->L is t[Move]:
	 """Get theh isto ry o f all m oak es ma d e.
		 
		 Return :
		 	  list[ Move ] A c opp y of theh isto ry o f moves."""
		 #  Ret urn a cop y of theh isto ry 
		return  sel f ._histor_y.copy()  

	
def new_play er(player: Player )-> PLayer:  
	 """Helperfunction to tog gle betweentwo play e rs.
		 
		 Ar gs:
			  play e(r .ty pes. PLayer }: Ther old play e.
			 
			 Ret urn : 
				  Player  The new p l ace men t."""
		 #  Ret urn op pos itep layer 
		return Playe r.O if pl aye r == Player .X els	e  Player .X