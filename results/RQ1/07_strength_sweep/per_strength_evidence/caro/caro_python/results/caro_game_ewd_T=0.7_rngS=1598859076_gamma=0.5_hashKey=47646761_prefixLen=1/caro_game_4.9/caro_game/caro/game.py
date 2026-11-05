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
    Represents a Caro game instance with full game mechanics.

    This class handles game orchestration including board management,
    player turns, win conditions, and game resets while maintaining
    a consistent and predictable state.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a new CaroGame instance.
        
        Args:
            size: The dimension of the square board (defaults to 15 for standard game).
            first_player: The player to start the game (defaults to Player.X).
            
        Raises:
            ValueError: If size is less than 1.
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
        
        This method performs validation according to strict precedence rules:
        1. Check if game has already ended (GameOverError)
        2. Check board bounds (InvalidMoveError)  
        3. Check if cell is occupied (InvalidMoveError)
        4. Place player marker and update state
        
        Args:
            row: The zero-based row index of the cell where move is attempted.
            col: The zero-based column index of the cell where move is attempted.
            
        Raises:
            GameOverError: If move is attempted after game has ended.
            InvalidMoveError: If move is out of bounds or occupies a cell.
        """
        # Rule 1: Game over check - if not IN_PROGRESS, raise GameOverError immediately
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()
        
        # Rule 2: Boundary check - if not in bounds, raise InvalidMoveError
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()
        
        # Rule 3: Occupancy check - if not empty, raise InvalidMoveError
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()
        
        # All validations passed - now execute the move
        
        # Place the player marker
        self._board.set_cell(row, col, self._current_player)
        
        # Record the move in history
        move = Move(row, col, self._current_player)
        self._history.append(move)
        
        # Check for win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            # Set the appropriate win status and winner
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle player since the game has ended
            return
        
        # If no win, check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            # Do NOT toggle player since the game has ended
            return
        
        # If no win or draw, proceed to next player and keep game in progress
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """
        Reset the game to initial state.
        
        This method clears the board, resets the history, winner, and status
        to their initial values, and restores the starting player.
        """
        # Reinitialize the board to empty state
        self._board = Board(self._board.size)
        # Clear the history
        self._history.clear()
        # Reset the status to in_progress
        self._status = Status.IN_PROGRESS
        # Clear the winner
        self._winner = None
        # Restore current player to first player
        self._current_player = self._first_player

    def board(self) -> List[List['Player | None']]:
        """
        Return a snapshot of the current board state.
        
        Returns:
            A deep copy of the board's internal grid representation.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Return the player whose turn it currently is.
        
        Returns:
            The Player object representing the current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """
        Return the current status of the game.
        
        Returns:
            The Status enum value indicating the current game condition.
        """
        return self._status

    def winner(self) -> Player | None:
        """
        Return the player who won the game, if any.
        
        Returns:
            The Player who won if the status is X_WON or O_WON; otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """
        Return the history of moves made in the current game.
        
        Returns:
            A shallow copy of the history list containing all recorded Moves.
        """
        # Return a shallow copy to prevent external modification
        return self._history.copy()