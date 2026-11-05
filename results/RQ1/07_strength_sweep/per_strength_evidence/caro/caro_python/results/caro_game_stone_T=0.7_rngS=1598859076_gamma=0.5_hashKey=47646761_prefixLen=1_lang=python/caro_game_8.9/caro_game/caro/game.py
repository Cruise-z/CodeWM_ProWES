"""
Orchestrator for the CaroGame engine.

This module contains the CaroGame class which handles game 
state transitions, validation precedence, win detection, 
and turn management.
"""

from typing import List, Optional
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """
    Represents a CaroGame instance with full game orchestration.
    
    This class handles game turn management, validation checks,
    win condition detection, and game reset capabilities.
    """
    
    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a CaroGame with specified parameters.
        
        Args:
            size (int): Dimensions of the square game board (defaults to 15).
            first_player (Player): Which player goes first (defaults to Player.X).
            
        Note:
            Initializes internal game components:
              - Creates board (with given or default size)
              - Sets up first player and current tracker
              - Sets up initial status and game tracking
              - Creates empty move history
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a game move at the specified position.
        
        This method implements strict validation precedence:
        1) Game over checks (GameOverError before any other checks)
        2) Boundary check (InvalidMoveError if out of board)
        3) Occupancy check (InvalidMoveError if position occupied)
        4) Successful execution (update state, detect win, advance turn)
         
        Args:
            row (int): Row index for move.
            col (int): Column index for move.
             
        Raises:
            GameOverError: If called after game has finished (won/drawn).
            InvalidMoveError: If move is out of board bounds or on an already occupied cell.
        """
        # Step 1: Game over validation - raise GameOverError if not IN_PROGRESS
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Game already ended with status "
                               f"{self._status.value}")
        
        # Step 2: Boundary check
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Position ({0}, {1}) is out of board bounds.".format(row, col))

        # Step 3: Occupancy check
        if not self._board.is_empty(row, col):
           raise InvalidMoveError("Position ({0}, {1}) is occupied".format(row, col))

        # Step 4: Execute move if valid
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Detect if this move caused win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Win detected - set final status and record winner
            if self._current_player == Player.X:
                 self._status = Status.X_WON
                 self._winner = Player.X
                 # Do NOT change current player as the win is final
                 return
            else:
                 self._status = Status.O_WON
                 self._winner = Player.O
                 return

        # If no win, then check for a draw
        if self._board.is_full():
            self._status = Status.DRAW
            return
        
        # If neither won nor drew, continue play and switch player
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """
        Reset the CaroGame instance back to initial setup.
        This includes:
          - Clearing the board
          - Clearing the history
          - Setting the status back to 'IN_PROGRESS'
          - Setting winner back to None
          - Setting the current player to match the starting player
          
        Note:
           Does not alter game configuration (like board size or first player),
           only resets game progress.
        """
        self._board = Board(self._board.size)
        self._history = []
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._current_player = self._first_player  

    def board(self) -> List[List[Optional[Player]]]:
        """
        Return a snapshot of the current game board.
        This is the external view of the board without direct mutation capability.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Return the player whose turn it currently is.
        """
        return self._current_player  

    def status(self) -> Status:
        """
        Return the current game status (inProgress, X_WON, O_WON, OR DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """
        Return the player responsible for last move that resulted in a game win, if any.
        If no winner exists yet (inProgress or draw), returns None.
        """
        return self._winner 

    def history(self) -> List[Move]:
        """
        Return a shallow list snapshot of the recorded game move history.
        Changes made to this list do not affect the internal game tracking.
        """
        return self._history[:]  # Shallow clone