"""CaroGame engine implementing move validation, turn management, and win detection."""

from typing import List, Optional, Tuple
from .board import Board
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """Engine coordinating Caro game logic, validation, and state transitions."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Args:
            size: Number of rows/columns in square board; must be >= 1.
            first_player: Player to start the game (default is X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Process a move attempt and update game state accordingly.

        Validation follows strict precedence:
        1) If status != IN_PROGRESS: raise GameOverError before other checks.
        2) If not board.in_bounds(row, col): raise InvalidMoveError.
        3) If not board.is_empty(row, col): raise InvalidMoveError.
        On successful placement:
        - Record move in history.
        - Check for winning sequence.
        - Update winner/status if won.
        - Toggle player if game continues.
        - Check for drawn game if no victory.

        Args:
            row: Vertical coordinate of move.
            col: Horizontal coordinate of move.

        Raises:
            GameOverError: If move is attempted after game has ended.
            InvalidMoveError: If move is invalid (out of bounds or occupied).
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
                self._winner = Player.X
                return
            else:
                self._status = Status.O_WON
                self._winner = Player.O
                return

        # Draw/continue checks
        if self._board.is_full():
            self._status = Status.DRAW
        else:
            # Not full and no win - proceed to next player
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """
        Reset game to initial state.

        Clear history, restore board to empty, reinitialize status to
        IN_PROGRESS, set the winner back to None, and reset the current
        playing order according to original first_player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """
        Get a copy of the current board matrix.

        This returns a deep copy (list with new inner list objects)
        representing the current board grid state.

        Returns:
             List of Lists representing current board occupancy.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Get the player who is to make the next move.

        Returns:
             Player whose turn it currently is.
        """
        return self._current_player

    def status(self) -> Status:
        """
        Get the current status of the Caro game.

        This indicates if the match is ongoing, who the winner is,
        or if the board is full in a drawn game.

        Returns:
             Status enum reflecting current state.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """
        Get the winner if the match has ended with a victor.

        This will return None if the status is not a completed game.

        Returns:
             Player that has won if the status indicates a completed game;
             Otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """
        Get a copy (shallow) of the list of moves executed.

        This allows external clients (like UIs) to review
         previous actions taken in this game session.

        Returns:
             Shallow copy list of all Moves made in this game.
        """
        return self._history[:]