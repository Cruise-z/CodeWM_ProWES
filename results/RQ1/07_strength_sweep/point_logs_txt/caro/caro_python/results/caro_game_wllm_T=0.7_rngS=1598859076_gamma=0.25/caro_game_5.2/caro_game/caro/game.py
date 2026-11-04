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
           - Check for victory condition (5 in a row)
             - On winning move, update status and winner then return
             - On non-winning move, if full-board: set to DRAW, else toggle player
          
        Args:
            row: The row index of the desired move position.
            col: The column index of the desired move position.
            
        Raises:
            GameOverError: When move is attempted after game completion.
            InvalidMoveError: When move position is invalid or illegal at the moment.
        """
        # Step 1: Ensure game state allows for more moves
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Validate move position bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Ensure target cell is unoccupied
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Step 4: Apply the move to board state
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Step 5: Determine win status
        if has_five_or_more(self._board, row, col, self._current_player):
            # Update game state for victory and winner
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle player, as this would be the last move of the game.
            return
        
        # Step 6: Determine a draw (no winner yet, but board is full) 
        if self._board.is_full():
            self._status = Status.DRAW
            # No winner set here since draw is not a win
            # Do NOT toggle player, as this would be the last move of the game.
            return
        
        # Step 7: No win or draw: game continues - change current player
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """
        Reset the game state to initial conditions.
        - Clear board state to empty cells (None values)
        - Clear move history list
        - Reset current status to IN_PROGRESS 
        - Reset winner indicator to None
        - Reset current player to first player
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Player | None]]:
        """
        Get a snapshot of current board state.
        
        Returns:
            A new 2D list reflecting current board state values.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Get the player currently on-turn.
        
        Returns:
            The Player enum representing whose turn it is.
        """
        return self._current_player

    def status(self) -> Status:
        """
        Get the current game state status.
        
        Returns:
            The Status enum representing the game's condition.
        """
        return self._status

    def winner(self) -> Player | None:
        """
        Get the player who won the game.
        
        Returns:
            The Player who won, or None if still in progress or drawn.
        """
        return self._winner

    def history(self) -> List[Move]:
        """
        Get a record of all played moves.
        
        Returns:
            A list of Move objects in chronological order.
        """
        return self._history[:]