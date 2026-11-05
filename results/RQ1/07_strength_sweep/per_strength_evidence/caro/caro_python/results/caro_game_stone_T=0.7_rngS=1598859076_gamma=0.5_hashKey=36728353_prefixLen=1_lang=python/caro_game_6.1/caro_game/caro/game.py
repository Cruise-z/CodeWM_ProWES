"""CaroGame engine orchestrating turns, validation precedence, state transitions, and reset."""

from typing import List, Optional, cast

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Engine for Caro game logic.

    Orchestrates game turns, validation, win detection, and state management.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: Board size; must be positive integer.
            first_player: Player to start the game.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move for the current player.

        Validation follows strict precedence:
        1) If status != IN_PROGRESS: raise GameOverError before other checks
        2) If not board.in_bounds(row, col): raise InvalidMoveError
        3) If not board.is_empty(row, col): raise InvalidMoveError

        On successful placement:
        - Updates board with new stone
        - Appends move to history
        - Checks for five or more in a row
        - Updates status and winner if won
        - Otherwise toggles current player or marks draw

        Args:
            row: Row index where move is attempted.
            col: Column index where move is attempted.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move violates rules.
        """
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        if has_five_or_more(self._board, row, col, self._current_player):
            # Win detected
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle _current_player after win
        elif self._board.is_full():
            # Game ends in Draw
            self._status = Status.DRAW
        else:
            # Game continues
            # Toggle next player
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Reset game to initial state.

        Restores empty board, clear history, winner, and status to IN_PROGRESS.
        Sets _current_player back to initial _first_player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Retrieve current board state as matrix.

        Returns:
            Deep copy of the board grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieve the player who is to make the next move.

        Returns:
            Current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """Retrieve current game status.

        Returns:
            Current game outcome or progress status.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieve the winner if the game has ended in win.

        Returns:
            Winning Player if the status is X_WON or O_WON; else None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve the complete move history.

        Returns:
            Shallow copy of the list of moves (moves cannot be mutated externally).
        """
        return self._history[:]