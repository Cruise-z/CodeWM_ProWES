"""Orchestration engine for the Caro game.

This module implements the core CaroGame class, which manages
the game state, enforces turn logic, handles move validation,
and determines wins and draws.
"""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for the Caro (Five Men's Morris) implementation.

    This class manages the game state, including the board, current player,
    game status, and move history. It orchestrates game rules, validation,
    and transitions between game states.
    """

    def __init__(
        self, 
        size: int = 15, 
        first_player: Player = Player.X
    ) -> None:
        """Initialize a new CaroGame instance.

        Args:
            size: The dimension of the square board. Must be >= 1.
            first_player: The player who starts the game. Default is Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move for the current player at the given position.

        The method enforces validation precedence:
        1. Game status must be IN_PROGRESS; otherwise raise GameOverError
        2. Position must be inBounds; otherwise raise InvalidMoveError
        3. Cell must be empty; otherwise raise InvalidMoveError
        On success:
         - Place stone at board location
         - Append Move(record) to history
         - Check for win condition
         - If win, set status to X_WON or O_WON and set winner
         - If no win and board full, set status to DRAW
         - Otherwise, toggle player

        Args:
            row: The row index where the stone is to be placed.
            col: The column index where the stone is to be placed.

        Raises:
            GameOverError: If the current game status is not IN_PROGRESS.
            InvalidMoveError: If the coordinates are invalid or occupied.
        """
        # 1. Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2. Check if position is within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3. Check if cell is already occupied
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Place stone
        self._board.set_cell(row, col, self._current_player)
        
        # Record move in history
        move_record = Move(row, col, self._current_player)
        self._history.append(move_record)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            # No win, check for draw
            self._status = Status.DRAW
        else:
            # Continue game, toggle player
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to initial state.

        Resets the board to empty, clears history, sets the status
        back to IN_PROGRESS, and resets the current player to the first player.
        """
        self._board = Board(15)  # Reinitializing with default size
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get the current board representation.

        Returns:
            A deep copy of the current board's cell state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the current player.

        Returns:
            The player whose turn it is.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current State of the game.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player if any.

        Returns:
            The player who won, or None if still in progress or drawn.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of all moves made in the current game.

        Returns:
            The list of moves in the current game, from first to last.
        """
        return self._history[:]