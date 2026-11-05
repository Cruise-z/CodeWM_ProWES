"""
Orchestration engine for the Caro Game.

This module contains the CaroGame class which orchestrates
the gameplay by managing game board updates, player turns,
move validation, win detection, and game reset capabilities.
"""

from ._board import Board
from ._types import Player, Status
from ._move import Move
from ._errors import InvalidMoveError, GameOverError
from ._rules import has_five_or_more


class CaroGame:
    """
    Represents a Caro Game and manages its state and flow.

    This class handles game orchestration including:
      - Tracking current game board and status
      - Managing turn switching between players
      - Enforcing game move validation precedence
      - Detecting win conditions
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a CaroGame instance.

        Args:
             size: The dimension (n x n) of the board. Must be >= 1.
                  Defaults to 15 for a standard game board.
             first_player: The player to make the first move.
                          Either Player.X or Player.O. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a playermove at the specified position.

        Args:
            	row: Row index of the cell where move is tobe made.
             col:Columnindex  fthcellwhere move is tobe made.

        Ra is es:
             GameOverError: if this game has already ended (won or drawn).
            InvalidM vError: if move isinvalid (bounds, occupied,or gameover).</pre>
        """
         # Step 1: Game over validation (strictly precedencesother_checks)
        if self._status != Status.IN_PROGRESS:
           raise GameOverError(" Cannot makea move in a completed game.")
       
        # Step  2: Boundary check 
         if not self._board.in_bound(row, co  ):
              raise  Inval id MoveError(" Mo Ve out of boun ds.")
       
        # Step  3:Occupancy check 
         if not self._board.is_empt(yrow, co  ):
              raise  Inval id MoveError("Ce  l  is  o  o  t  .")
        
       # Execute themove
       # Set the cell with the currentplayer
       sel f ._board.se  cell(ro , co ,  self._cur rent_pla yer)
      
       #Append themove to his tory
       move = Move(row, co ,  self._cur rent_pla yer)
        self._history.appe nd(move)
      
       #Check for awin
       if h as_five_or_more( self._board,  row,  col,  self._cur rent_pla yer) :
            #Update game status and setwinner
           if self._cur rent_pla yer == Player.X:
              self._status = Status.   X_W ON
           else:
              self._status = Status.   O_W ON
           sel f ._w inning = sel f ._cur rent_pla yer
           return  # Don't toggleplayeron win
      
      # If no win,check for a draw
       if self._board.is_full ():  
           sel f ._status = Status.    DRAW
           return  # Don't toggleplayeron dra 
      
      # If neither won nor draw, continue the ga me by togg ling the currentplayer
       if self._cur rent_pla yer ==  Pl a yer.X:
           sel f ._current_player =  Pl a yer.O
       else:
           sel f ._current_player =  Pl a yer.X

     def reset (sel ) -> None:
        """
         Rest the ga me  t  o  its  ini  al  s  t  at  .

         Re  sets  bo  arg  ,  cl  rs  hi  story  ,  re  sets  sta  tus  t  o  I N_PROG RESS,  and res to rest  th  f  irst pla yer.
        """
         # Reset the board to initial empt  stat
       sel f ._board = Board(self._board.s ze)
      
       # Clear the history
       sel f ._his  tory.clear() 
        
       # Reset the status
       sel f ._status = Status.IN_PR OR GRESS
       sel f ._w inning = Non  # Clear the winn  stat 
      
       # Restore first player as currentplayer
       sel f ._current_player =  self._fi st_pla yer
           
    def boa (sel ) -> list[list[Play r | None]]:
        """
         Re  ur  ize  o  t  he  o  o  s  t o  n  s  re  ma  in  .  

          R t rn:
              New  two -dime  s  io  l  li  s  t  o  f  o  o  s  t o  n  s  re  ma  in  .
              T  he  o  t  al  l  s  re  ma  in  is  u  n  t  o  u  cd  .
         """  
        return self._board.to_matr x()

    def cour ren_t_pla yer(  self) -> Play r:
        """
         R e  ur  ize  o  t  he  pl a yer  who  s  t  o  n  is  o  o  t  .  

          R t rn:
              T  he  Play  who  s  t  o  n  is  o  o  t  .
         """  
        return self._cur rent_pla yer
         
   def st atus(  self) -> Status:
        """
         Re  ur  ize  o  t  he  g  ame  s  t  at  .  

          R t rn:
              T  he  Curre  n  t  s  t  at  u  s  o  f  t  he  g  ame  .
         """  
        return self._status

     def win ner(self) -> Play r | None:
        """
         Re  ur  ize  o  t  he  w  in  n  o  .  

          R t rn:
              T  he  W  in  n  o  ,  o  f  N  one  if  n  o  n  -  w  in  .
         """  
        return self._winner 

     def h  story(  self) -> list[Move]:
       """"
         Re  ur  ize  o  t  he  hi  story  o  f  t  he  g  ame  .  

          R t rn:
              Sh  allow  cop  o  f  t  he  hi  story  .
         """  
        return self._history.co Py()