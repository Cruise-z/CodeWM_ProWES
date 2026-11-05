"""
Orchestrator for the CaroGame engine.

This module contains the CaroGame class which coordinates the gameplay,
including move validation,Turn management, win detection, and game reset.
"""

from typing import List
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """
    Represents the CaroGame engine responsible for orchestrating play.

    This class maintains the board state, tracks the current and
    starting players, manages the game status, and handles game resets.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a CaroGame instance.

        Args:
             size: The dimension of the playing board (defaults to 15).
             first_player: The player to make the first move (defaults to Player.X).
               
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
         Execute a player's move at the specified coordinates.

        Args:
             row: The zero-based row index where move is attempted.
             col: The zero-based column index where move is attempted.

        Raises:
             GameOverError: if move is attempted after game has finished.
             InvalidMoveError: if move is Out-of-bound or on an Occupied space.

        Note:
             History is updated and game status is changed according to outcome.
        """
         # Validate  Game status first
        if self._status != Status.IN_PROGRESS:
             raise GameOverError("Game has already ended.")
         
          # Validate  bounds
        if not self._board.in_bounds(row, col):
           raise  InvalidMoveError("Position out of board bounds.")
         
          # Validate  cell is free
        if not self._board.is_empty(row, col):
           raise  InvalidMoveError("Position is occupied.")
         
          # Execute move
        self._board.set_cell(row,  col,  self._current_player)
        move = Move(row,  col,  self._current_player)
        self._history.append(move)
         
          #Check for Win
        if has_five_or_more( self._board,  row,  col,  self._current_player):
           win_status = Status.X_WON if self._current_player ==  Player.X else   Status.O_WON
           self._status =win_status
           self._winner =self._current_player
           return  # Don't toggle players after.win
         
          #Check for Full board ( Draw )
        if self._board.is_full():
            self._status = Status.DRAW
           return  # Don't toggle players after.Draw
         
          #No Win or draw,  Toggle player
        self._current_player = Player.O if self._current_player ==  Player.X else  Player.X

     def reset (self) -> None:
        """
         Restore game to initial pristine conditions.

        Resets:
           -Board to Empty (all cells None)
           -History list to Empty
           -Winner to None
           -status to-IN_PROGRESS
           - Current player to original First Player

        Note:
             Game state is fully reset without requiring new instance.
        """
         self._board = Board(self._board.size)
         self._history = []
         self._winner = None
         self._status = Status.IN_PROGRESS
         self._current_player =self._first_player


   def board(self) -> List[List[Player | None]]:
        """
         Get a snapshot of the current Board configuration.

        Return:
             A deep-copy of the internal Board's grid .
         """  
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
         Get the Player currently scheduled to make the next Move.

        Return:
             the Player (either  x or o) whose turn is next.
        """
         return self._current_player


   def status(self) -> Status:
        """
         Get the current game Status.

        Return:
             the current game Status (in Progress, X_WOn, O_WOn, or  draw).
         """  
        return self._status


   def winner (self) -> Player | None:
        """
         Get the Player who  won  if any.

        Return:
             Winner Player if Status is X_WOn or  O_WOn,  None  Otherwise.
        """
         return self._winner


   def history(self) -> List[Move]:
       """"
         Get a shallow Copy of the Move  History.

        Return:
             A list containing  all Moves recorded.
        """   
        return self._history[:]  # ShallowCopy