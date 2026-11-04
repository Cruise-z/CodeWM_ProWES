"""
Orchestration engine for the Caro game implementation.

This module contains the CaroGame class which orchestrates the game flow,
managing player turns, validating moves, checking for wins/draws, and
maintaining game state.

The engine enforces the correct validation precedence and handles
all state transitions according to Caro rules.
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
    Orchestration engine for a Caro (Gomoku) game.
    
    This class manages the complete lifecycle of a Caro game,
    including board management, player turns, win/draw detection,
    and game state transitions.
    """
    
    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a new CaroGame instance.
        
        Args:
            size: The size of the square board (defaults to 15)
            first_player: The player to make the first move (defaults to Player.X)
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: List[Move] = []
    
    def move(self, row: int, col: int) -> None:
        """
        Make a move at the specified coordinates.
        
        Args:
            row: The zero-based row index of the cell to play in
            col: The zero-based column index of the cell to play in
            
        Raises:
            GameOverError: If the game has already ended (won/draw)
            InvalidMoveError: If the move is invalid due to bounds or occupancy
        """
        # Validation order is critical
        # 1. Check if game is still in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()
        
        # 2. Check board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()
        
        # 3. Check if cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()
        
        # All validations passed, proceed with the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)
        
        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Set the appropriate win status and winner
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle player since the game has ended
        else:
            # Not a win, check for draw
            if self._board.is_full():
                self._status = Status.DRAW
            else:
                # Game continues, switch player
                self._current_player = Player.O if self._current_player == Player.X else Player.X
    
    def reset(self) -> None:
        """
        Reset the game to its initial state.
        
        This method clears the board, resets the history, winner, and
        current player to the starting configuration.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []
    
    def board(self) -> List[List[Player | None]]:
        """
        Get a snapshot of the current board state.
        
        Returns:
            A deep copy of the board's grid as a 2D list
        """
        return self._board.to_matrix()
    
    def current_player(self) -> Player:
        """
        Get the player whose turn it currently is.
        
        Returns:
            The Player object representing the current active player
        """
        return self._current_player
    
    def status(self) -> Status:
        """
        Get the current game status.
        
        Returns:
            The Status enum value indicating the current game state
        """
        return self._status
    
    def winner(self) -> Player | None:
        """
        Get the player who won the game, if any.
        
        Returns:
            The winning Player if the status is X_WON or O_WON; otherwise None
        """
        return self._winner
    
    def history(self) -> List[Move]:
        """
        Get the history of moves made in the current game.
        
        Returns:
            A shallow copy of the history list (tests shouldn't mutate)
        """
        return self._history.copy()