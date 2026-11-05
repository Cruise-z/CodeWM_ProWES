"""Engine for Caro game orchestration.

The CaroGame class manages the complete game lifecycle including:
- Turns and state transition
- Validation precedence
- Win/Drew detection
- History recording
- Reset behavior
"""

from typing import List, Optional, cast
from .board import Board
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """Core game logic orchestrator for Caro.

    This class encapsulates all aspects of Caro game play including:
    - Managing board state and turns
    - Validating moves per Caro rules
    - Detecting win conditions
    - Tracking move history
    - Resetting game to initial state
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: Side length of the square board. Default is 15.
            first_player: Player to make the first move. Default is X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Play a turn, updating the board and state according to Caro rules.

        Validation rules are strictly ordered:
        1) First verify game is IN_PROGRESS; if not, raise GameOverError
           (this takes priority over all other checks)
        2) Check if the position is in bounds; if not, raise InvalidMoveError
        3) Check if the position is already occupied; if so, raise InvalidMoveError

        On successful placement:
        - Record a history entry
        - Check for a winning sequence
           * If win detected: set status to winner's win status, set the winner,
             do NOT advance the current player
           * ElseIf full board: set status to DRAW, do NOT advance the player
           * Else: advance the current player
           (If win detected, final state isn't IN_PROGRESS)

        Args:
             row: 0-based index specifying row coordinate.
             col: 0-based index specifying col coordinate.

        Raises:
             GameOverError: If the current status is not Status.IN_PROGRESS.
             InvalidMoveError: If the position is invalid (out of bounds or already occupied).
        """
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations pass, proceed with move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        if has_five_or_more(self._board, row, col, self._current_player):
            # Win detected
            if self._current_player == Player.X:
                self._status = Status.X_WON
                self._winner = Player.X
                # Do not change player
                return
            else:
                self._status = Status.O_WON
                self._winner = Player.O
                # Do not change player
                return
        else:
            # Not won, check for full board (DRAW)
            if self._board.is_full():
                self._status = Status.DRAW
                # Do not change player
                return
            else:
                # Game proceeds, flip player
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Clear the board, history, and reset state, returning the board to initial state.

        This returns all internal state variables to defaults:
        - _status: Status.IN_PROGRESS
        - _winner: None
        - _current_player: Set equal to self._first_player
        - _history: Empty list
        - _board: Reinitialized to empty state
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Provide a deep copy snapshot of the current board.

        This allows external clients (like UIs or analysis tools) to visualize
        or analyze board states safely without risk of mutation.

        Returns:
             Deep copy (nested list) representing current board occupancy.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieve the player who is due to make the next move.

        This is typically used to determine whose action is expected.

        Returns:
             Player whose turn follows.
        """
        return self._current_player

    def status(self) -> Status:
        """Retrieve the current state of the match.

        This indicates if the match is ongoing, who the winner is, or if a
         draw has occurred.

        Results:
             Match status: either IN_PROGRESS, O_WIN, or DRAW.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieve the winner if the match has concluded.

        This is only valid (non-None) when the status is X_WON or O_WON.

        Results:
             Winning Player if the match has ended in win, else None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve a list of all completed moves in this game.

        This is typically used for replaying or analysis of the match.

        Results:
             Shallow copy (list reference) to internal history list.
        """
        return self._history[:]