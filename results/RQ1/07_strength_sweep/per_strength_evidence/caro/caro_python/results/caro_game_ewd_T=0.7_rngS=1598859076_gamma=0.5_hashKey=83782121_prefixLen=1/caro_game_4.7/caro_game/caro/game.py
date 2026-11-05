"""
Engine implementation for the Caro game.

This module implements the CaroGame class, which orchestrates the game state,
handles move validation, turn management, win/draw detection, and history tracking.
"""

from typing import List, Optional

from .board import Board
from .errors import InvalidMoveError, GameOverError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Represents the Caro game engine.
    
    This class manages the game state and handles all game-related operations
    such as making moves, checking game status, and resetting the game.
    
    Attributes:
        _board (Board): The game board.
        _current_player (Player): The player who is currently active.
        _first_player (Player): The player who started the game.
        _status (Status): The current status of the game.
        _winner (Player | None): The winning player if the game has ended.
        _history (List[Move]): A record of all moves made during the game.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.
        
        Args:
            size (int): The size of the square board. Defaults to 15.
            first_player (Player): The player who goes first. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified position.
        
        This method handles the complete flow of making a move, including
        validation checks, updating the board, checking for wins or draws,
        and managing the game state.
        
        Args:
            row (int): The row coordinate of the move.
            col (int): The column coordinate of the move.
            
        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is outside the board or on an occupied cell.
        """
        # Check if the game is over first - this has highest precedence
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()
            
        # Validate the position is within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()
            
        # Validate the cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()
            
        # Make the move
        self._board.set_cell(row, col, self._current_player)
        
        # Record the move in history
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)
        
        # Check if this move resulted in a win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Don't change player as game is over
            return
            
        # Check if the board is now full (draw condition)
        if self._board.is_full():
            self._status = Status.DRAW
            return
            
        # Toggle player if game continues
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.
        
        This will clear the board, reset the game state, and restore the starting
        conditions. The current player will revert to the first player.
        """
        # Reset the board to an empty state
        # Note: This creates a new Board instance which is simpler to manage
        # and avoids potential issues with mutable board state
        self._board = Board(self._board.size)
        
        # Reset all game state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.
        
        Returns:
            List[List[Optional[Player]]]: A deep copy of the board grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player who is currently active.
        
        Returns:
            Player: The current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.
        
        Returns:
            Status: The current game status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner of the game if applicable.
        
        Returns:
            Player | None: The winning player if the game has ended in a win, 
            None otherwise.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the list of all moves made during the game.
        
        Returns:
            List[Move]: A shallow copy of the move history.
        """
        return self._history.copy()