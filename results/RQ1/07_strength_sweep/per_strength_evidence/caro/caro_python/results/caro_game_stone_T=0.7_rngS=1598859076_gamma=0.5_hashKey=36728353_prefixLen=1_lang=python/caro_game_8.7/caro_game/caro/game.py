"""CaroGame engine implementing move validation, turn management, and win detection."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Engine coordinating Caro game operations including moves, validation, and state tracking.

    This class manages the board, turn order, win conditions, and maintains a history
    of all moves. The interface is designed to enforce the proper game progression and
    prevent invalid operations.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: Board width and height. Default is 15.
            first_player: Player to start the game. Default is X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Play a turn, updating the board and state.

        Validation follows strict precedence:
        1. If status != IN_PROGRESS: raise GameOverError before other checks.
        2. If not board.in_bounds(row, col): raise InvalidMoveError.
        3. If not board.is_empty(row, col): raise InvalidMoveError.
        On successful validation:
        - Place stone at (row, col) for current player.
        - Record this Move in history.
        - Check win condition:
           * Win: set status to winner's win status, set and freeze _winner.
             Do NOT alternate player.
           * No Win:
              - Check if board is full (Draw):
                 * Set status to Status.DRAW.
              - Otherwise (Continue): toggle current player and remain IN_PROGRESS.

        Args:
            row: Board index of the row (0-based) to place the player stone.
            col: Board index of the col (0-based) to place the player stone.

        Raises:
            GameOverError: If the current status is not Status.IN_PROGRESS.
            InvalidMoveError: If the position is invalid or already occupied.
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
            if self._current_player == Player.X:
                self._status = Status.X_WON
                self._winner = Player.X
                return
            else:
                self._status = Status.O_WON
                self._winner = Player.O
                return

        if self._board.is_full():
            self._status = Status.DRAW
        else:
            # Only toggle if we're still in progress
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Clear the board, history, and reset state."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Provide a copy-safe representation of the board.

        This is the external view of the board, safe for inspection without
        risking accidental mutation. Callers can safely modify the return value.

        Returns:
             Deep copy (as flat lists) representing current board content.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieve the player who is to make the next move.

        Returns:
             Player whose turn it currently is.
        """
        return self._current_player

    def status(self) -> Status:
        """Retrieve the current state of the match.

        This property is essential for understanding game progression and
        enabling external consumers (like UIs or AI) to make decisions.

        Returns:
             Game status reflecting current state.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieve the player who achieved a winning position, if available.

        This is only valid once the match has concluded and there is indeed a winner.
        Calling this method while game is in progress or in Draw state
         will return None.

        Returns:
             Winning Player if the status is X_WON or O_WON, None if no declared.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Provide a copy-safe history list of played turns.

        This allows external components to review past moves, enabling
         replay functionality or analysis.

        This method returns a copy; modifications to it won't affect internal state.

        Returns:
             Shallow copy (list reference) to internal history.
        """
        return self._history.copy()