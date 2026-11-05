"""CaroGame engine implementing move validation, turn management, and win detection."""

from typing import List, Optional, final

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Engine coordinating Caro game logic, validation, and state transitions."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: Width and height of the square board. Default is 15.
            first_player: Player to start the game. Default is X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Play a move for the current player.

        Validation follows strict precedence:
        1. If status != IN_PROGRESS: raise GameOverError before other checks
           (state is not modified)
        2. If not board.in_bounds(row, col): raise InvalidMoveError
        3. If not board.is_empty(row, col): raise InvalidMoveError

        On successful placement:
        - Record move in history
        - Check for a winning move
           - Win: set status to WINNER status, set _winner, do not change player
           - Draw: set status to DRAW if board is full
           - Otherwise: switch player and continue IN_PROGRESS

        Args:
             row: 0-based vertical board index
             col: 0-based horizontal board index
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

        # Win check
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not change player: winning move ends the turn
        elif self._board.is_full():
            # Game ends in Draw
            self._status = Status.DRAW
        else:
            # Game proceeds to next player
            # Swallow the toggle if the last move resulted in win or draw
            if self._status == Status.IN_PROGRESS:
                self._toggle_current_player()
            # We don't actually change state since it's already IN_PROGRESS above
    def _toggle_current_player(self) -> None:
        """Toggle between Player.X and Player.O."""
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Restart the board, clear all history, and reset the player order."""

        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Snapshot current board matrix.

        Provides external access to current board content without risk of
         accidental modification.

        Returns:
             Deep copy (list.copy() for lists, and individual elements preserved)
             representing current board content.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieve the player who is to make the next move.

        This property is mutable only via the internal reset method or after
         a normal move.

        Returns:
             Player whose turn it currently is.
        """
        return self._current_player

    def status(self) -> Status:
        """Retrieve the current state of the Caro game.

        This property is mutable only via the internal reset method or after
         a normal move.

        Returns:
             Status representing the current state of the Caro game.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieve the winner if the status is X_WON or O_WON.

        This property is mutable only via the internal reset method or after
         a normal move.

        Returns:
             Player that has won the match, or None if the match hasn"t been won yet.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve the chronological list of moves in this game.

        This property is mutable only via the internal reset method or after
         a normal move.

        Tests will not attempt to mutate history directly, and thus can treat
         returned list as read-only.

        Returns:
             Shallow copy (list.copy()) of the list of moves (if modified, doesn’t
             affect internal history).
        """
        return self._history[:]