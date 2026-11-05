"""
Orchestration engine for the Caro game implementation.

This module contains the CaroGame class which orchestrates the gameplay logic,
including move validation, turn management, win/draw detection, and game state
transitions. It serves as the primary interface for interactively playing the game.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.move import Move
    from caro.types import Player, Status

from caro.board import Board
from caro.move import Move
from caro.types import Player, Status
from caro.rules import has_five_or_more
from caro.errors import InvalidMoveError, GameOverError


class CaroGame:
    """
    Represents a Caro game instance with full game orchestration logic.
    
    This class handles all aspects of the Caro game gameplay including:
    - Managing board state and turn alternation
    - Validating moves according to game rules
    - Detecting win conditions
    - Tracking game history and current status
    - Providing accessors for game state inspection
    
    The game starts with Player.X going first by default, and continues until
    a player achieves five stones in a row or the board fills with no winner
    (draw).
    """
    
    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a new CaroGame instance.
        
        Args:
            size: The dimension of the square game board (defaults to 15).
            first_player: The player to start the game (defaults to Player.X).
            
        Raises:
            ValueError: If board size is less than 1.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: List[Move] = []
    
    def move(self, row: int, col: int) -> None:
        """
        Execute a player move at the specified coordinates.
        
        This method performs the following validations in order:
        1. Checks that the game is still active (IN_PROGRESS) - raises GameOverError if not
        2. Checks that the target coordinates are within board bounds - raises InvalidMoveError if not
        3. Checks that the target cell is empty - raises InvalidMoveError if not
        
        On successful validation, the move is recorded on the board and game state is updated
        according to win or draw conditions.
        
        Args:
            row: The zero-based row index of the target cell.
            col: The zero-based column index of the target cell.
            
        Raises:
            GameOverError: If the game has already ended (won/drawn).
            InvalidMoveError: If move is out of bounds or targets an occupied cell.
        """
        # Step 1: Game over validation
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()
        
        # Step 2: Boundary check
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()
        
        # Step 3: Occupancy check  
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()
        
        # All validations passed - execute the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)
        
        # Check for win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            # Win detected, set appropriate status and winner
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle current player since the game has ended
        else:
            # Not a winning move, check for draw
            if self._board.is_full():
                self._status = Status.DRAW
                # Reset winner to None since there's no winner
                self._winner = None
            else:
                # Game continues, switch player
                # Alternate between Player.X and Player.O
                if self._current_player == Player.X:
                    self._current_player = Player.O
                else:
                    self._current_player = Player.X
    
    def reset(self) -> None:
        """
        Reset the game to initial state.
        
        This method clears the board, resets game history, resets the player turn
        to the starting player, resets the game status to IN_PROGRESS, and clears any winner.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []
    
    def board(self) -> List[List['Player | None']]:
        """
        Get a snapshot of the current game board.
        
        Returns:
            A deep copy of the internal board representation. Modifications to this
            result do not affect the internal game board.
        """
        return self._board.to_matrix()
    
    def current_player(self) -> Player:
        """
        Get the player whose turn it currently is.
        
        Returns:
            The Player (Player.X or Player.O) whose turn it currently is.
        """
        return self._current_player
    
    def status(self) -> Status:
        """
        Get the current game status.
        
        Returns:
            The Status (IN_PROGRESS, X_WON, O_WON, or DRAW) representing current game state.
        """
        return self._status
    
    def winner(self) -> Player | None:
        """
        Get the player who won the game, if any.
        
        Returns:
            The Player who won if the game ended in a win, None otherwise.
        """
        return self._winner
    
    def history(self) -> List[Move]:
        """
        Get a shallow copy of the move history.
        
        Returns:
            A list containing copies of the Move records representing all played moves.
            Modifying this list does not affect the internal game history.
        """
        # Returning a shallow copy to prevent external modification of the internal list
        return self._history[:]  # This creates a shallow copy of the list