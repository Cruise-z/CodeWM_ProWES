"""CaroGame engine implementing move validation, turn management, and win detection."""

from typing import List, Optional, cast

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Engine coordinating Caro game logic, validation, and state transitions."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Args:
            size: Board width/height; must be >= 1.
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
        Process a game move.

        Validation follows strict precedence:
        1) If status != IN_PROGRESS: raise GameOverError immediately.
        2) If not in bounds: raise InvalidMoveError.
        3) If cell occupied: raise InvalidMoveError.
        On successful validation:
        - Place stone at (row, col).
        - Record.Move in history.
        - Check for winning move.
        - If win, set status and winner.
        - Otherwise, check for full board (DRAW).
        - Toggle next player if nothing happened.

        Args:
            row: Target board row.
            col: Target board column.

        Raises:
            GameOverError: If move is attempted after game ended.
            InvalidMoveError: If move violates rules (out of bounds or occupied).
        """
        if self._status != Status.IN_PROGRESS:
            raise cast(GameOverError, GameOverError("Cannot move: game is over"))

        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Move is outside the board")

        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Target cell is already occupied")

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
            # Do not change player
        elif self._board.is_full():
            # Game ends in Draw
            self._status = Status.DRAW
        else:
            # Game continues
            # Next player
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """
        Reset game to initial state.

        Clear the board, history, winner, and reset state.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """
        Get a copy of the current board.

        Returns:
            A snapshot of the board grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Get the player who is to make the next move.

        Returns:
            Active Player (Player.X or Player.O).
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

        Returns:
             Winning Player if the status is X_WON or O_WON, otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """
        Get the list of moves in this game.

        Returns:
             List of all Moves made in this game.
        """
        return self._history.copy()