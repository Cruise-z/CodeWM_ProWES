"""
Orchestrator for the Caro (Gomoku) game.

This module contains the CaroGame class which manages the game state,
processes moves, enforces game rules, and handles game transitions.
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
    Represents a Caro (Gomoku) game instance.
    
    This class manages the game board, tracks the current player,
    handles move validation and processing, determines game outcomes,
    and maintains the history of moves made during the game.
    
    Attributes:
        _board (Board): The game board.
        _current_player (Player): The player whose turn it is.
        _first_player (Player): The player who starts the game.
        _status (Status): Current game status (in progress, win, draw).
        _winner (Player | None): The winning player if any.
        _history (list[Move]): List of moves made during the game.
    """
    
    def __init__(self, size: int = 15, first_player: Player = Player.X):
        """
        Initialize a new CaroGame instance.
        
        Args:
            size (int): The dimension of the square board (defaults to 15 for standard Gomoku)
                       Must be greater than or equal to 1.
            first_player (Player): The player to begin the game (defaults to Player.X)
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history: List['Move'] = []
    
    def move(self, row: int, col: int) -> None:
        """
        Process a player's move at the specified coordinates.
        
        This method performs the following validations in order:
        1. Check if the game is still in progress; raise GameOverError if not
        2. Check if row and col are within board bounds; raise InvalidMoveError if not
        3. Check if the target cell is empty; raise InvalidMoveError if not
        
        If all validations pass, it places the current player's marker at the
        position and updates the game state based on the outcome.
        
        Args:
            row (int): Row index of the target cell
            col (int): Column index of the target cell
            
        Raises:
            GameOverError: If move is attempted after game has ended
            InvalidMoveError: If move is out of bounds or targets an occupied cell
        """
        # Validation order is critical - enforce strict sequence
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Game is over - no moves allowed")
        
        # Validate board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Position is out of board bounds")
        
        # Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Position is already occupied")
        
        # All validations passed - execute the move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)
        
        # Check for a winning pattern
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine winner based on current player
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle the player - game has ended
            return
        
        # If no win, check for a draw
        if self._board.is_full():
            self._status = Status.DRAW
            # Do NOT change current player - game has ended
            return
        
        # If neither win nor draw, proceed to next player
        self._toggle_current_player()
    
    def reset(self) -> None:
        """
        Reset the game to initial state.
        
        This method clears the board, resets the history,
        resets the status to in_progress, clears any winner,
        and restores the starting player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []
    
    def _toggle_current_player(self) -> None:
        """Switch the current player to the other player."""
        if self._current_player == Player.X:
            self._current_player = Player.O
        else:
            self._current_player = Player.X
    
    def board(self) -> List[List['Player | None']]:
        """
        Return a snapshot of the current board state.
        
        Returns:
            list[list[Player | None]]: A deep-copy of the board's internal grid
        """
        return self._board.to_matrix()
    
    def current_player(self) -> Player:
        """
        Return the player whose turn it currently is.
        
        Returns:
            Player: The active player
        """
        return self._current_player
    
    def status(self) -> Status:
        """
        Return the current game status.
        
        Returns:
            Status: The game status (IN_PROGRESS, X_WON, O_WON, DRAW)
        """
        return self._status
    
    def winner(self) -> 'Player | None':
        """
        Return the player who won the game, if any.
        
        Returns:
            Player | None: The winning player if game ended in a win, None otherwise
        """
        return self._winner
    
    def history(self) -> List['Move']:
        """
        Return a shallow copy of the move history.
        
        Returns:
            list[Move]: A list containing all the moves that were played
        """
        return self._history[:]  # Shallow copy