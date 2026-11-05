"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Orchestrates the Caro game state and rules.

    This class manages the game board, player turns, move validation, win/draw detection,
    and game reset functionality. It follows a strict validation order for moves and
    maintains a history of all moves made during the game.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The dimension of the square board. Defaults to 15.
            first_player: The player to start the game. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move for the current player at the specified coordinates.

        The method performs strict validation in the following order:
        1. If game status is not IN_PROGRESS, raise GameOverError.
        2. If coordinates are out of bounds, raise InvalidMoveError.
        3. If cell is occupied, raise InvalidMoveError.
        4. Otherwise, place the stone, record the move in history, and check win/draw conditions.

        Args:
            row: The row index of the move.
            col: The column index of the move.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is invalid due to bounds or occupancy.
        """
        # Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Check if move is within board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Check if cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed -- make the move
        self._board.set_cell(row, col, self._current_player)
        self._history.append(Move(row, col, self._current_player))

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not change player since game is over
            return

        # Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # No win or draw - proceed to next player
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears the board, resets history, and restores initial game settings:
        - Empty board
        - Clear history
        - Status set to IN_PROGRESS
        - Winner cleared
        - Current player set to first player
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the internal board grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the current active player.

        Returns:
            The player ('X' or 'O') whose turn it is.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current game status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner of the game, if any.

        Returns:
            The winning player ('X' or 'O') if the game was won, None otherwise.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the move history.

        Returns:
            A shallow copy of the list containing all moves made in the game.
        """
        return self._history.copy()