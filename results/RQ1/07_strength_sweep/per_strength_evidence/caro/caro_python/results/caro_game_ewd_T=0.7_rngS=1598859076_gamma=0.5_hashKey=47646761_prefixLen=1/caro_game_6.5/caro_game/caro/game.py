"""
Orchestrator for the Caro game implementation.

This module contains the CaroGame class which orchestrates the gameplay,
including move validation, win detection, game state management, and
turn handling.

Classes:
    CaroGame: Main game class that manages the board, player turns,
              move validation, win detection, and game reset functionality.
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
    Represents a Caro game instance with complete gameplay logic.
    
    This class handles all aspects of the Caro game:
    - Managing board state 
    - Tracking player turns and game status
    - Enforcing game rules and move validation
    - Detecting wins and draws
    - Providing access to current game state
    
    Attributes:
        _board: The game board represented as a 2D list.
        _current_player: The player whose turn it currently is.
        _first_player: The player who starts the game.
        _status: Current game status.
        _winner: The player who won if the game ended in a win.
        _history: Sequence of moves that were played.
    """
    
    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a new CaroGame instance.
        
        Args:
            size (int): The size of the square board. Defaults to 15.
            first_player (Player): Which player goes first. Defaults to Player.X.  
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a move for the current player at the specified position.
        
        This method implements the core gameplay logic with strict validation
        precedence as defined by the Caro rules:
        1. Check if game is still active (not ended)
        2. Validate if position is in bounds
        3. Validate if position is available
        4. Place player stone on the board if valid
        5. Check for win condition
        6. Check for draw condition
        7. Toggle player turn for next move
        
        Args:
            row (int): Row coordinate where player wants to place a stone.
            col (int): Column coordinate where player wants to place a stone.
                    
        Raises:
            GameOverError: If move is attempted after game has already ended.
            InvalidMoveError: If move is out of board bounds or on an already occupied cell.
        """
        # Step 1: Game over validation
        # If current status is anything other than IN_PROGRESS, then game has finished
        # Raise exception without changing state or updating history  
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Game already ended.")
        
        # Step 2 & 3: Position validation
        # Validate the requested coordinates are on the board and available
        # If validation fails, raise error without side effect
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Position out of board bounds.")
        
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Position already occupied.")
            
        # Step 4-7 : Execute move and update state 
        # Place the current player stone on the board  
        self._board.set_cell(row, col, self._current_player)
        # Track this move in the history  
        move = Move(row, col, self._current_player)
        self._history.append(move)
        # Determine if this move caused the current player to win
        # If player has 5+ stones in a straight line, then game has finished
        win_detected: bool = has_five_or_more(
            self._board, 
            row, 
            col, 
            self._current_player)
        # Update game status appropriately depending on outcome
        # If current move resulted in a winning sequence
        # Then mark game as complete with winner
        # Don't toggle the player since the current move ended the match
        # If no win yet ...
        # If board became full, it's a draw
        # Else the match continues and we toggle the player to continue play    
        if win_detected: 
            # Game is now over because of win
            # Set appropriate win status and keep winner
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player  # Winner can't change after game end
        elif self._board.is_full():
            # Game is now over because of draw
            self._status = Status.DRAW 
        else:
            # Game continues
            # Next players turn
            self._current_player = Player.X if self._current_player == Player.O else Player.O

    def reset(self) -> None:
        """
        Reset the game to initial configuration.
        
        This method clears game board to initial emptiness,
        resets the history and game status to initial settings.
        """
        # Clear the board to initial emptiness
        self._board = Board(self._board.size)
        # Clear move history  
        self._history = []
        # Reset state indicators to initial configuration
        self._status = Status.IN_PROGRESS
        self._winner = None  
        # Restore first player as starting
        self._current_player = self._first_player  
    
    def board(self) -> List[List[Player | None]]:
        """
        Return a snapshot of the current game board.
        
        This provides an immutable copy of the board's current layout
        suitable for external inspection (UI/display/serializing).
        
        Return:
           List[List[Player | None]] : A new 2d list containing current game board.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Return the player whose turn it currently is.
        """
        return self._current_player  

    def status(self) -> Status:
        """
        Return the current status of the game.
        """
        return self._status
    
    def winner(self) -> Player | None:
        """
        Return the player who won if the current game ended in a win.
        Return None for ongoing games or draws.
        """
        return self._winner  

    def history(self) -> List[Move]:
        """
        Return a shallow list-like copy of the history of all played moves.
        """
        return self._history[:]  # Shallow clone prevents mutation externally