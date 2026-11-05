"""
Orchestrator for the CaroGame engine.

This module contains the CaroGame class which handles game 
state transitions, validation precedence, win detection, 
and turn management. It serves as the primary interface 
for playing the CaroGame.
"""

from typing import List, Optional
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """
    Represents a CaroGame instance with full game orchestration logic.
    
    This class handles:
    - Game state management (player turn, game status)
    - Input validation and move coordination
    - Win/draw detection
    - Game history tracking
    - Game state restoration
    
    Usage:
        game = CaroGame()
        game.move(7, 7)  # Place X in center
        game.current_player()  # Returns Player.O
    """
    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a CaroGame with optional custom size and starting player.
        
        Args:
            size (int): Dimensions of the square game board. Defaults to 15.
            first_player (Player): Which player goes first. Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a player move at the specified position.
        
        Enforce strict validation order:
        1) If game is not in_progress, raise GameOverError immediately
        2) Validate positional bounds
        3) Validate positional occupation status
        4) If valid, place the player stone and update state
        
        Args:
            row (int): Row index for move placement.
            col (int): Column index for move placement.
            
        Raises:
            GameOverError: If move attempted after game ended.
            InvalidMoveError: If move violates game constraints (bounds/occupation).
            
        Note:
            After a successful move, game status is updated if:
             - Win detected: sets status to corresponding X_WON/O_WON and records the player
             - Draw detected: sets status to DRAW
             - Continue: alternates current player
        """
        # Step 1: Game over validation
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Game already ended with status: {}".format(self._status.value))
        
        # Step 2: Boundary check
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Position ({}, {}) is out of board bounds.".format(row, col))

        # Step 3: Position availability 
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Position ({}, {}) is already occupied".format(row, col))

        # Step 4: Execute move if valid
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Win check
        if has_five_or_more(self._board, row, col, self._current_player):
            # Set status and record winner
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do NOT change current player after game end
            return

        # If no win, then check for a draw
        if self._board.is_full():
            self._status = Status.DRAW
            # Do NOT change current player after game end
            return

        # If neither won nor drew, proceed to next player
        self._toggle_current_player()
        
    def reset(self) -> None:
        """
        Reset the CaroGame instance to initial configuration.
        This includes:
        - Clear the board
        - Clear move history
        - Set status back to in_progress
        - Set current and starting players to original player
        - Clear recorded winner
        """
        self._board = Board(self._board.size)
        self._history = []
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._current_player = self._first_player
                
    def board(self) -> List[List[Optional[Player]]]:
        """
        Return a snapshot of the current game board.
        This is the public view of the board's state.
        Changes made to this returned matrix do not affect internal grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Return the player whose turn it currently is.
        """
        return self._current_player
                
    def status(self) -> Status:
        """
        Return the current game status indicator.
        """
        return self._status
                
    def winner(self) -> Optional[Player]:
        """
        Return the player who caused the current game to terminate,
        if any (either a winner or a draw). Return None for ongoing games.
        """
        return self._winner
                
    def history(self) -> List[Move]:
        """
        Return a shallow list containing copies of the Move records
        for all completed moves in chronological sequence.
        """
        # Returning copy to prevent external modification of history
        return self._history.copy()
        
    def _toggle_current_player(self) -> None:
        """
        Internal helper method to alternate between Player.X and Player.O.
        """
        if self._current_player == Player.X:
            self._current_player = Player.O
        else:
            self._current_player = Player.X