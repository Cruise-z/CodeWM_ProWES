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
          
        Args:
            row: The row index of the desired move position.
            col: The column index of the desired move position.
            
        Raises:
            GameOverError: When move is attempted after game completion.
            InvalidMoveError: When move position is invalid or illegal per rules.
        """
        # Step 1: Ensure game state allows for moves
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Validate move position bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Ensure target cell is unoccupied
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Step 4: Apply the move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for victory after this move
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine win status and winner
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle player, game over!
            return

        # No win, so consider draw condition (full board)
        if self._board.is_full():
            self._status = Status.DRAW
            # No winner in a draw
            self._winner = None
            # Do NOT toggle player, game over!
            return
        
        # Game continues: toggle player for next turn
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """
        Reset the game state to initial conditions: clean board,
        empty history, initial status, first player restored.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Player | None]]:
        """
        Get a deep copy of the current board state for visualization.

        Returns:
            A new 2D list reflecting current board state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Get the player whose turn it currently is.

        Returns:
            The Player enum representing the current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """
        Get the current status of the game.
        
        Returns:
            The Status enum representing the current game state."
        """
        return self._status

    def winner(self) -> Player | None:
        """
        Get the player who won the game.
        
        Returns:
            The Player who won, or None if game still in progress or drawn.
        """
        return self._winner

    def history(self) -> List[Move]:
        """
        Get a shallow-copy of the game history list for analysis.
        
        Returns:
            A list of Move objects in chronological order.
        """
        return self._history[:]