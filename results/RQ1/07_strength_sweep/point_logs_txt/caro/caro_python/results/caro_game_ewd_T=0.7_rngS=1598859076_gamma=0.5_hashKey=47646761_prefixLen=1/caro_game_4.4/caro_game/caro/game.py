"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Engine for orchestrating Caro game play.

    This class handles game state management, move validation, win/draw detection,
    and turn management. It enforces the canonical rules and sequencing of the game.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new CaroGame.

        Args:
            size: The dimension of the square board (defaults to 15).
            first_player: The player to start the game (defaults to Player.X).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified coordinates.

        Args:
            row: The row index of the move.
            col: The column index of the move.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is out of bounds or occupies a non-empty cell.
        """
        # Validate 1: Game is still in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate 2: Move is within board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate 3: Cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Execute move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle player when win occurs
            return

        # Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            # Do NOT toggle player when draw occurs
            return

        # Game continues: toggle current player
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears the board, resets the history, winner, and status,
        and restores the starting player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the board's grid as a list of lists.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The Player (X or O) whose turn it currently is.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The Status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player if the game has been won.

        Returns:
            The Player who won if the status is X_WON or O_WON; otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a snapshot of the move history.

        Returns:
            A shallow copy of the history list.
        """
        return self._history[:]