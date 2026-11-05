"""CaroGame engine implementing core game logic and state orchestration.

The CaroGame class manages the complete game lifecycle including:
- Turn taking and player switching
- Input validation and precedence
- Win/draw condition detection
- History recording
- Reset behavior
"""

from typing import List, Optional
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Core game orchestration logic for Caro (Gomokuro/ Five in a Row).

    This class implements game state transition, validation, and win condition
    checks according to Caro game rules.
    """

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
        """Play a turn, updating the board and state.

        Validation follows strict precedence:
        1) If status != IN_PROGRESS: raise GameOverError before other checks
           (state changes not allowed if already over)
        2) If not board.in_bounds(row, col): raise InvalidMoveError
           (out of range coordinates)
        3) If not board.is_empty(row, col): raise InvalidMoveError
           (occupied cell)

        On successful completion:
        - Place stone at (row, col)
        - Record_move in history
        - Check win condition
           - Win: set status to winner's win status and winner, do not switch player
           - Draw: set status to DRAW if board full
           - Otherwise: switch to other_player and continue

        Args:
            row: zero-based index row of the desired move
            col: zero-based index column of the desired move

        Raises:
            GameOverError: If attempt to make a move when game is already over
            InvalidMoveError: If move is invalid due to bounds or cell occupancy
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
            else:
                self._status = Status.O_WON
                self._winner = Player.O
            # Do NOT set next _current_player since game is finished
        elif self._board.is_full():
            # Game ends in Draw
            self._status = Status.DRAW
        else:
            # Game continues, swap to other_player
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Clear the board, history, and reset state variables to initial conditions.

        Restores the board to empty state, erases previous actions,
        resets status to "IN_PROGRESS", and restores current player
        choice to original first_player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Provide an independent snapshot of the current board.

        This allows external clients (like UI) to display the board without
        risk of mutation from ongoing play.

        Returns:
             Deep copy (list) representing the board matrix.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieve the player who is to make the next move.

        This is the player who owns the current active state.

        Returns:
             Player (either X or O) to make the upcoming move.
        """
        return self._current_player

    def status(self) -> Status:
        """Retrieve the current state of the overall game.

        This indicates if the match is ongoing, completed with a winner,
        or ended in stalemate.

        Returns:
             Game status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieve the winner of the match if the status indicates win.

        Should be None except during and after X_WON or O_WON statuses.

        Returns:
             Winning Player (either X or O) or None if the match is still in progress or drawn.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve the list of moves executed thus far.

        Provides historical data for replay or analysis purposes.

        Returns:
             Shallow copy (list) representing the sequence of moves in play order.
        """
        return self._history.copy()