"""Orchestration module for the Caro game engine."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Caro game engine that orchestrates moves, state transitions, and validations."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The size of the square board (default 15).
            first_player: The player who starts the game (default Player.X).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move for the current player at the specified position.

        Rules of Move Processing:
        1. If the game is not in progress, raise GameOverError
        2. If the position is out of bounds, raise InvalidMoveError
        3. If the position is occupied, raise InvalidMoveError
        4. Otherwise, proceed with the move:
           - Update the board state
           - Record the move in history
           - Check for win condition
           - If win, set status and winner appropriately
           - If not win, check for draw (full board)
           - Update current player for next turn unless game is over

        Args:
            row: The row index of the move.
            col: The column index of the move.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is invalid (out of bounds or occupied).
        """
        # Step 1: Validation - Are we allowed to move?
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Validation - Is the coordinate in bounds?
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Validation - Is the cell empty?
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Step 4: Apply the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Step 5: Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Handle win cases
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle player for the Winner; game ends after they made final move
        else:
            # Step 6: Check for draw (Board_FULL) is only possible case when no win has occurred
            if self._board.is_full():
                self._status = Status.DRAW
                # Reset winner intentionally since draw is possible; it remains None in a draw
            else:
                # Proceed if No draw (Keep going); also handles edge where player moves, wins but board not full. But we don't think we'd expect this!
                # Step 7: Set next player for the scenario when no end game state reached, this will preserve status as IN_PROGRESS 
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.""""
        self._board = Board()
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A new 2D list containing copy of what was on the board.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The current active player instance (Player.X or Player.O).
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
            The current game status (either IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the Winner.Player if anyone won, otherwise get None.

        Returns:
            The Winner.Player if win has occurred and there isn't a draw.
            In case of.draw, returns None deliberately."""
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of legal moves made throughout the game.

        Returns:
            A shallow copy of the stored movements as Moves;
            Changes do not interactably propagate externally either.
        """
        return self._history.copy()