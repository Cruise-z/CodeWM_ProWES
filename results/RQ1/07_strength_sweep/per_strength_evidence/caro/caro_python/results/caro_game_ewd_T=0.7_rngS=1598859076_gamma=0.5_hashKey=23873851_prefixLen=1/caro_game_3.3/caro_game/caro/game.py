"""Orchestration engine for the Caro game.

This module implements the CaroGame class which orchestrates the game state,
validates moves, handles turns, detects wins/draws, and manages the game history.
"""

from typing import List, Optional, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.move import Move
    from caro.types import Player, Status
    from caro.errors import InvalidMoveError, GameOverError

from caro.board import Board
from caro.move import Move
from caro.types import Player, Status
from caro.errors import InvalidMoveError, GameOverError
from caro.rules import has_five_or_more


class CaroGame:
    """Main game engine for Caro (Five-in-a-Row) gameplay.

    Manages the game state, validates moves, handles turns, detects wins/draws,
    and maintains a history of all moves.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The size of the square board (default 15).
            first_player: The player who starts the game (default Player.X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified position.

        Validates the move according to Caro rules and updates the game state.
        Raises exceptions if the move cannot be made.

        Args:
            row: The row index where the move should be made.
            col: The column index where the move should be made.

        Raises:
            GameOverError: If the game has already ended (win or draw).
            InvalidMoveError: If the move is out-of-bounds or the cell is occupied.
        """
        # Check if the game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Check if the cell is already occupied
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed; make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not change player since game is over
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Toggle player for next turn
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        Clears the board, resets the game state, history, and player turn.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional['Player']]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the current board represented as a nested list.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The Player who should make the next move.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current Status of the game (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player if the game has ended in a win.

        Returns:
            The Player who won the game, or None if the game hasn't ended in a win
            or has ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the complete move history.

        Returns:
            A shallow copy of the move history list.
        """
        return self._history.copy()