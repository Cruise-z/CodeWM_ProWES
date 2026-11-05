"""Game engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Engine class managing Game state for the Caro game.
    
    Orchestrates turns, moves, state transitions, victory/draw detection, 
    and game history. Uses Board, Move, Player, Status, errors, and rules.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.
        
        Args:
            size: The dimension of the square board grid. defaults to 15.
            first_player: The player to start the game. defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Process a move, updating game state including checking win/draw conditions.
        
        Follows strict validation precedence:
        1. First, if game is Over, raise GameOverError
        2. Then ensure move position is inBounds
        3. Then ensure position is unoccupied
        4. Then make the move, update history and board state
        5. Then evaluate win or draw conditionals
        6. Finally handle player switch or game finish
                
        Args:
            row: Zero-based row index, expected between 0 and board.size - 1, inclusive.
            col: Zero-based column index, expected between 0 and board.size - 1, inclusive.
            
        Raises:
            GameOverError: When move requested but game state reports end game.
            InvalidMoveError: When move position fails any validity requirement:
                - out of bound coordinates,
                - position already occupied.
        """
        # Step 1: Early exit if game over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()
                
        # Step 2: Validate inBounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()
                
        # Step 3: Validate empty space
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Step 4: Apply the move to board state              
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)  

        # Step 5: Determine win or draw conditionals
        player_won = has_five_or_more(self._board, row, col, self._current_player)
        if player_won:
            # Set status and winner appropriately, but keep current_player fixed 
            # to match who produced last action in win-condition trigger path 
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            # No win but board is full => draw
            self._status = Status.DRAW
        else:
            # Game continues: Switch current player for next legal turns
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset board state for a new game.
        
        Reverses the game state such that the board is completely empty and 
        available again (no moves, player, or win status), with a fresh history list. 
        
        Preserves stored _first_player setting, which may differ from 
        self.player() after game progression. After resets, player reverts _current_player 
        according to initial starting value (the first_player setting, which may differ at
        start of new, but previously-occurred games).
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []
                
    def board(self) -> List[List[Optional[Player]]]:
        """Provide the current board state for analysis or rendering.
        
        Returns:
            A fresh list of lists copy of current board state for safe inspection.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieve currently active player to make decision in this turn.
        
        Returns:
            The Player who will move next according to current ruleset and game state.
        """
        return self._current_player
    
    def status(self) -> Status:
        """Retrieve current status, determining playability or game completion outcome.
        
        Returns:
            The current status (either ongoing, or win/draw) of the game.
        """
        return self._status
    
    def winner(self) -> Optional[Player]:
        """Get the player who successfully secured a winning configuration.
        
        Can reliably indicate if a draw (no winner) or win has occurred, but 
        only relevant to return non-None values in case status indicates X_WON or O_WON.
        
        Returns:
            The Player who met victory terms or None if current status indicates no victory established
             (draws and incomplete battles).
        """
        return self._winner
            
    def history(self) -> List[Move]:
        """Retrieved a record of all played moves, oldest action to recent one.
        
        Provides a new (shallow) collection of Move objects for analysis or 
        post-processing needs, such as replay functionality etc.  Does not
        return pointers or references back the actual internal state of self, which  
        remains intact during access of such information.

        Returns:
            A list of Move objects in chronological order reflecting game plays up until now.
        """
        return self._history.copy()