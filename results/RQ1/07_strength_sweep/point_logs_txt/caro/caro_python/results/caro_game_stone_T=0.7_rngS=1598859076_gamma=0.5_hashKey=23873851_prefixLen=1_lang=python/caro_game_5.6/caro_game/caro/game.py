"""Orchestration engine for the Caro game."""

from typing import List, Optional
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Orchestrates the Caro game state, moves, and win conditions.

    Attributes:
        _board: The game board.
        _current_player: The player whose turn it is.
        _first_player: The first player in the game.
        _status: Current game status.
        _winner: Player who won, if applicable.
        _history: History of all moves.
    """

    def __init__(
        self, size: int = 15, first_player: Player = Player.X
    ) -> None:
        """Initialize the CaroGame.

        Args:
            size: Board size (must be >= 1).
            first_player: Player who goes first.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified location.

        Validates the move against game state and board constraints,
        updates the board, and determines game outcome.

        Args:
            row: Target row.
            col: Target column.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is invalid (out of bounds or
                occupied).
        """
        # Validate game state first
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Check board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Check if cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed; proceed with move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = (
                Status.X_WON if self._current_player == Player.X else Status.O_WON
            )
            self._winner = self._current_player
            # Do not toggle player; game ends here
        else:
            # Check for draw
            if self._board.is_full():
                self._status = Status.DRAW
            else:
                # Toggle player for next turn
                self._current_player = (
                    Player.O if self._current_player == Player.X else Player.X
                )

    def reset(self) -> None:
        """Reset the game state to initial conditions.

        Resets the board, history, winner, and current player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board.

        Returns:
            A matrix representing the current state of the board.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it is.

        Returns:
            The current player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get current game status.

        Returns:
            Game status.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get winner if game has ended in a win.

        Returns:
            Winning player, or None if game is in progress or drawn.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get move history.

        Returns:
            List of all Moves made in this game.
        """
        return self._history[:]