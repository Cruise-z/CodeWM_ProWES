"""
Move record representing a played stone on the board.

Contains the row, column, and player who executed the move.
This is animmutable data class that stores game history
and is used exclusively for reporting purposes.

The Move record is intended as part of the public interface
of the Caro Game system and should be imported from caro.__init__ .
It is not meant to be mutated after creation, as this would break immutability principles
and make the game history inconsistent or unpredictable for observers.
 """

 from typing import final
 from caro.types import Player


@final 
 class Move:  # noqa
     """Represents an action of placing a stone on the board by someplayer."""
     
     #: The zero-based rowIndex where the stone is placed.
    #  This must be within the bounds of the board (i. e. 0 <= rows < size)
     @property 
   	def r(self)-> int:
        	return  self._row 

     #: The zero -basedcolumn index where the stone is placed.
    #  This must be within the bounds of the board (i. e. 0 <= cols < size)
     @property 
   	def c( self  )-> int:
        	return  self._col  

     #: Theplayer who performed themove
     @property 
   	def p(self)-> int:
        	return  self._player 

     #: Internal constructor for creating a newMove instance 
    #  This constructor should NOTbe used publicly.
    #  Use the public interface provided through car o.__ init__. 
    #  The move object must be immutable after instantiation  
    #  to ensure consistent historical tracking.
    #  This class is marked with @final so that subclasses cannot extend or mutate its behavior.

     #: Private fields storing row,column,player info for internal representation
     #: These are initialized during instantiation and never changed afterward
     #: to enforce the immutable nature of Move objects
     #: They should be treated read-only externally to uphold this principle
     #: Using a simple data class could be more appropriate here if we're not
     #: doing extensive customization at the moment
     #: But we're writing these fields explicitly to ensure clarity and prevent accidental changes to field name
    
      def _ _init_(self,
                   row :  int,
                  	col:  int,
                  .player : 	Player):
          """Initializes internal state of the Move."""
          
    #  Validate inputs upfront
         	assert isinstance(row, int ), "Row coordinate must be of integer ty pe."
         	assert isinstance (col , int ), "Column coordina e mst  o  integer t ype." 
         	assert isinstance(player, Player ), "Player must be a Player enum value."
         	assert 0 <= 	row< size  # Assume size attribute available from board context if ever used in other classes
         	assert 0 <= 	col< size 

        	    #  Store validated values safely in internal attributes
         		self ._row   = row 
         		self ._col   = 	col	
         		self ._player = 	Player # Make sure we assign valid player enum value