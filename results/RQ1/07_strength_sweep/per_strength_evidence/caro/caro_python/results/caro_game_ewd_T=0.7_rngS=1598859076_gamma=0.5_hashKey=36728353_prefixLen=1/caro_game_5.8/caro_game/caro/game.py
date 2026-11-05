"""Game engine implementation for the Caro game.

This module contains the CaroGame class which orchestrates the game logic,
including move validation, turn management, win detection, and state transitions.
"""

# The module follows the domain decomposition where game orchestration imports
# from board, move, types, errors, and rules. This ensures clean dependency
# structure and prevents cyclic imports.

__all__ = ["CaroGame"]

from typing import List, Optional, final

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


@final
class CaroGame:
    """Engine coordinating Caro game logic, state, and transitions.

    This class manages the complete game lifecycle including initializing
    the board, processing moves with validation, detecting wins/draws,
    updating player turns, maintaining history, and resetting to initial state.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game with specified board size and first player.

        Args:
            size (int): The width and height of the square board, must be >= 1.
                        Defaults to 15 (standard Caro size).
            first_player (Player): The player who goes first. Defaults to Player.X.

        Raises:
            ValueError: If size < 1.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Process a game move attempt at the specified coordinates.

        This method validates the move according to Caro game rules and
        updates game state appropriately.

        Validation Order:
        1. If status != IN_PROGRESS: Raise GameOverError before other checks.
        2. If board.in_bounds(row, col): Raise InvalidMoveError.
        3. If board.is_empty(row, col): Raise InvalidMoveError.
        On Success:
        - Place stone at coordinates.
        - RecordMove() to history.
        - Check for win condition using has_five_or_more.
        - If win, update status and winner, do NOT toggle player.
        - Otherwise: if board.full, set status to DRAW, else toggle player.

        Args:
            row (int): Target board row.
            col (int): Target board column.

        Raises:
            GameOverError: If move is attempted after game has ended (WIN/DRAW).
            InvalidMoveError: If move is invalid per Caro game rules (out of bounds or cell occupied).
        """
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations pass: proceed with move.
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
            # Do NOT toggle _current_player on win
        elif self._board.is_full():
            # Game ends in Draw
            self._status = Status.DRAW
            # Winner remains None for DRAW
        else:
            # Game continues
            # Toggle player
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Resets the board, history, and status to initial game setup.

        This clears board to empty state, erases history,
        resets status to Status.IN_PROGRESS,
        and restores current player back to first_player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Returns a deep copy matrix representation of the current board.

        This allows external consumers (like viewers or analysis tools) to
        observe the board without directly mutating internal state.

        Returns:
            List[List[Optional[Player]]]: Deep copy matrix representing current board state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Returns the player who is due to make the next move.

        Returns:
            Player: Current active player (Player.X or Player.O).
        """
        return self._current_player

    def status(self) -> Status:
        """Returns the current state of the game (IN_PROGRESS, X_WON, O_WON, DRAW).

        Returns:
            Status: Current game outcome indicator.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Returns the winner if the current status indicates a win, otherwise returns None.

        This is typically used to check for a winning player (either X_WON or O_WON),
        and returns None for DRAW or IN_PROGRESS.

        Returns:
            Optional[Player]: Winning Player (Player.X or Player.O) or None if none won yet.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Returns a copy (shallow) of the list of moves in this game so far.

        This allows external consumers (like replays or analysis tools) to
        observe game progression without mutating the internal history.

        Returns:
            List[Move]: List of all Moves made in this game in chronological order.
        """
        return self._history.copy()