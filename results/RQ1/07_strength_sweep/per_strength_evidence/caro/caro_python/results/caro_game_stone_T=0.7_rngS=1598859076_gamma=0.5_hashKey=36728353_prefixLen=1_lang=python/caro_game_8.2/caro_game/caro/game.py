"""Engine implementation for Caro game logic.

The CaroGame class orchestrates game state, validation, and transitions
according to defined rules and precedence.
"""

from typing import List, Optional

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
        """
        Args:
            size: Width and height of the square board; must be >= 1.
            first_player: Player to start the game.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Process a move attempt at the specified coordinates.

        Validation follows strict precedence:
        1. If status != IN_PROGRESS: raise GameOverError before other checks.
        2. If not board.in_bounds(row, col): raise InvalidMoveError.
        3. If not board.is_empty(row, col): raise InvalidMoveError.

        On successful validation:
        - Place stone at (row, col) for current player.
        - Record this Move in history.
        - Check for five or more in a row.
        - If win: set status to winner's win status, set winner, do not change player.
        - Otherwise, check for full board (DRAW).
        - Otherwise, proceed to next player.

        Args:
             row: 0-based row coordinate of the desired move.
             col: 0-based column coordinate of the desired move.

        Raises:
             GameOverError: If the current status is not IN_PROGRESS.
             InvalidMoveError: If move is invalid (out of bounds or cell occupied).
        """
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations pass, now execute the move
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
            # Do NOT change player
        elif self._board.is_full():
            # Game ends in Draw
            self._status = Status.DRAW
        else:
            # Game continues, swap to other player
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Resets the game to its initial state."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """
        Get a deep copy snapshot of the current board.

        Returns:
             List of list of players or None (deep copy).
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Get the player who is to make the next move.

        Returns:
             Player whose turn it is.
        """
        return self._current_player

    def status(self) -> Status:
        """
        Get the current status of the game.

        Returns:
             Game status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """
        Get the winner if the game has ended in win.

        If the status is X_WON or O_WON, returns associated Player.
        Otherwise returns None.

        Returns:
             Winning Player or None if the status is not a win.
        """
        return self._winner

    def history(self) -> List[Move]:
        """
        Get a copy (shallow) of the list of moves.

        Tests will not attempt to mutate history, and can safely use
         returned list for inspection.

        Returns:
             Shallow copy (or Read-only View) of move history.
        """
        return self._history.copy()