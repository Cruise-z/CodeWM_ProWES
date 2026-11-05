"""
Game engine for the Caro (Five-in-a-row) game.
This module orchestrates game state transitions, move validation,
and win/draw detection according to the game's rules.
"""

from typing import List, Self

from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Orchestrates the game state for a Caro (Five-in-a-row) match."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a new Caro game.
        
        Args:
            size: The dimension of the square board (defaults to 15).
            first_player: The player to start the game (defaults to Player.X).
            
        Raises:
            ValueError: If the board size is less than 1.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Process a move by the current player at the specified position.
        
        Applies the game's validation rules in strict precedence:
        1. First, if the game is not in progress, raise GameOverError
        2. Then, if the position is out of bounds, raise InvalidMoveError
        3. Then, if the cell is occupied, raise InvalidMoveError
        4. Otherwise:
           - Mark the board cell
           - Record the move to history
           - Check for victory condition (5 in a line)
             - On winning move, update status and winner then return
             - On non-winning move, if full-board: set to DRAW, else toggle player
          
        Raises:
            GameOverError: When attempting move on a completed game.
            InvalidMoveError: When move position fails any validity rule.
        """
        # Step 1: Check that the game is in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Ensure the move position is within board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Ensure the board cell at the given row and column is unoccupied
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Step 4: Apply the move to the board state
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for victory after the new move
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine win status and winner based on who made the winning move
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle the player, as this would be the player making the final move
            # which has caused victory and thus, this game should be terminated here
        else:
            # No win -- check draw condition or proceed to next player
            if self._board.is_full():
                self._status = Status.DRAW
            else:
                # Continue to next player, but preserve status as IN_PROGRESS
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """
        Reset the game state to initial conditions.
        - Clear all board placements
        - Reset the game history
        - Reset the game state status
        - Reset the current player to first player
        - Reset the game winner if applicable
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Player | None]]:
        """
        Return a snapshot of current board state.
        
        Returns:
            A new 2D list containing current board state values.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Get the player whose turn it currently is to make a move.

        Returns:
            The Player who will act on next call to move().
        """
        return self._current_player

    def status(self) -> Status:
        """
        Get the current status of the game.
        
        Returns:
            The current State of the game.
        """
        return self._status

    def winner(self) -> Player | None:
        """
        Get the player who won the game.
        
        Returns:
            The Player who won the game; if still in progress or drawn returns None
        """
        return self._winner

    def history(self) -> List[Move]:
        """
        Provides a record of all played moves.

        Returns:
            A list of Move objects in chronological order.
        """
        return self._history[:]