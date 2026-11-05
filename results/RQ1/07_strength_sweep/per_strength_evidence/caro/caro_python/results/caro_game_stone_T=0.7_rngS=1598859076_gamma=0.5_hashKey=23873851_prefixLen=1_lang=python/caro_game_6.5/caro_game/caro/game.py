"""Orchestration engine for the Caro game."""

from typing import List, Optional
from .board import Board
from .move import Move
from .types import Player, Status
from .rules import has_five_or_more
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """Orchestrates the Caro game state, moves, and win/draw detection."""

    def __init__(
        self, size: int = 15, first_player: Player = Player.X
    ) -> None:
        """Initialize the CaroGame with a specified board size and first player.

        Args:
            size: The number of rows and columns in the square board.
                Must be >= 1.
            first_player: The player who starts the game.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move by the current player.

        Validates the move against game state and board constraints,
        updates the board, and checks for win/draw conditions.

        Raises:
            GameOverError: If the game has already ended (X_WON, O_WON, or DRAW).
            InvalidMoveError: If the move is out-of-bounds or on an occupied cell.
        """
        # 1) Validate game is not over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2) Validate board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3) Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Execute the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = (
                Status.X_WON if self._current_player == Player.X else Status.O_WON
            )
            self._winner = self._current_player
        else:
            # Check for draw
            if self._board.is_full():
                self._status = Status.DRAW
            else:
                # Switch to opponent
                self._current_player = (
                    Player.O if self._current_player == Player.X else Player.X
                )

    def reset(self) -> None:
        """Reset the game state to initial conditions.

        Resets the board to all None, clears history, resets the current
        player back to first player, and resets the game state to IN_PROGRESS.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Retrieve a snapshot of the current board.

        Returns:
            A deep copy of the current board grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieve the player whose turn it currently is.

        Returns:
            The current Player (X or O).
        """
        return self._current_player

    def status(self) -> Status:
        """Retrieve the current game status.

        Returns:
            The current Status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieve the player who won the game, if applicable.

        Returns:
            The winning Player if the game was won; None if the
            game is in progress or ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve a snapshot of all the moves played so far.

        Returns:
            A new list with copies (shallow) of all the recorded moves.
        """
        return self._history.copy()