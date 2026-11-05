"""Orchestrator for the Caro game logic."""
from typing import List
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Main game engine for the Caro game.

    This class manages the game state, including player turns, board updates,
    win/draw detection, move validation, and game lifecycle.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game instance.

        Args:
            size: The dimension of the square board. Must be >= 1.
            first_player: The player who starts the game. Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified coordinates.

        Args:
            row: The row index where the move is played.
            col: The column index where the move is played.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is invalid (out-of-bounds or on an occupied cell).

        Note:
            The order of validations follows strict precedence:
            1) Game status check comes first.
            2) Bounds check.
            3) Empty check.

            On successful play, history is updated and win/draw conditions are checked.
        """
        # 1) First check if the game is already over (no moves allowed)
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2) Verify that row/col coordinates are within board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3) Ensure that cell is unoccupied (empty) before making a move
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed. Make the move.
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check if the move results in win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # No toggle needed when game ends
            return

        # If the move didn't create a win, check if the game is a draw due to board fullness
        # If board full, then it's a draw and no player won, thus no toggle needed
        # Otherwise it's still in progress so continue turning
        elif self._board.is_full():
            self._status = Status.DRAW
            self._winner = None  # Explicitly clear the potential winner attribute when draw happens.
        # Game still in progress. Toggle the active player for next move.
        else:
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state."""
        self._board = Board()
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Player | None]]:
        """Return a snapshot of the game board."""
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Return the player who should make the next move."""
        return self._current_player

    def status(self) -> Status:
        """Return the current game status."""
        return self._status

    def winner(self) -> Player | None:
        """Return the winning player, if any."""
        return self._winner

    def history(self) -> List[Move]:
        """Return a shallow copy or viewable list containing the move history."""
        return self._history.copy()