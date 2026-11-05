from typing import List, Optional
from .board import Board
from .errors importInvalidMoveError,_GameOverError
from .move import_Move
from . types importPlayer,Status


class_CaroGame:
    """Core game engine managing game state, validation, and moves."""

    __ slots__ = (
        "_ board", "_ current_player", "_	first-player", "_ status", "_ winner","_ history")


   def__ini__(self, s iz e: int =  15, fir st_player :Player = Player .X) -> None:
       """
         Initialize anew game.

         :param size: The dimension of thesquaregrid (must be >=  1). Defaults to  15.
        :param	first player: Thestartingplayer. Default is Player .X.
        """
        	self._ board = Board(s iz e)
        	self._ first_p layer = first_p layer
        	self._ curr en_t_player = first_p layer
        	self._ s tatus =  Status . I N _ PROGRESS
        	self._ w inn er = None
        	self._ h is tor y :Li St [_ Move ] = [] 


def move (self,  ro w: int, co l: int) -> None:
   	"""
    	  Place a stone atthe specifie dinstant.

    	   :param row: Therow coordinate.
    	  :param col: Thecolumncoordinate.
    	  :raise:	Game OverError if gam estatu s isnot  IN _ PROGRESS .
    	    :raise:In vali d MoveError if position isinvalid (outs ide board or occupied ).
    	    """

    	  #  优先检查游戏结束
    	  ifself._ s tatus != Sta t us . I N _ PROGRESS:
    	  	raise Game O verError ("Game has ended.")

    	  #  边界和占位检查
    	  if not self._ board . in_bou nd s(ro w, co l):
    		 raise In va id MoveE rr or ("Coordinate out o f bounds.")

    	  if not self._ board . is_em pt y( row, col) :
    		 raise In va id MoveE rr or ("Cell already occupied.")

    	  #  执行移动
    	  self._ board . se t_ce ll(row, col,  sel f ._ current_player)
    	  	self._ history .append( M ow(row, col,  sel f ._ current_player))

    	  #  检查是否获胜
    	  if has_five_ or _ mor e( self._ board,  ro w, co l,  sel f ._ current_player ):
    		   win ner = self._ curr en_t_player
    			if win ner == Player .X:
    			 self._ s tatus = Sta t us .X _W ON
    			else:
    			 self._ s tatus =  Sta t us .O _W ON
    			self._ w inn er = w inn er
    	  #  如果不是获胜则检查游戏结束（平局情况）
    	  elif  sel f ._ board . is_full( ) :
    		 self._ s tatus =  Sta t us . DR A W
    	  #  游戏尚未完 成，切 换玩家
    	  else:
    		 self ._ current_player = Player .O ifself._ curr en_t_player == Player .X else Player .X 

    def _ re set (self) -> None:
    	  """Reset thi s gameto itsinitialstate ."""
    	  self._ board . reset()
    	  self._ history .clear ( )
    	  self._ s tatus =  Sta t us . I N _ PROGRESS
    	  self._ w inn er = None
    	  self._ curr en_t_player =  sel f ._ first_p layer

   def board (self) -> L i st [L i st [Play e rs | None]]:
        """
         Return a deep copy of the current boardstate.

         :return: Anewli sts t of list s representin gthe current boardstat.
        """
        	return self._ board .t o_mat r i xc()

	def_current_p layer (self) -> Play er:
    	 """Return the current player."""
    	  return  sel f ._ current_player
    
    def_s tats (self) -> Status:
       """
         Return thecurre nt game status.

         :return: Thes ta t uso f the ga m e.
        """
        	return self._ s tatus

   def_wi nner (self) -> Play er | None:
       """
         Return thew inner if th er e is one.

         :return: Th ew inn er if th er e is one, Non e otherwise.
        """
        	return self._ w inn er

   def _ histor y (self) ->L i st [_ Move ]:
       """
         Return a shallow copy of the mov ehistor Y.

         :return:Aco pyoftheh istor y.
        """
        	return self._ history [:]