"""Engine implementation for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for Caro logic.

    Orchestrates game state updates, validation, turn management, and win/draw
    detection.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The width and height of the square board (default is 15).
            first_player: The player who goes first (default is X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move for the current player at the specified coordinates.

        Validation follows strict precedence:
        1. If game is not in progress → raise GameOverError
        2. If move is out of bounds → raise InvalidMoveError
        3. If cell is not empty → raise InvalidMoveError

        On successful placement:
        - Updates board with new stone
        - Appends Move to history
        - Checks for win condition
        - Updates status and winner if won, or toggles player if in progress

        Args:
            row: The row coordinate for the move.
            col: The column coordinate for the move.

        Raises:
            GameOverError: If the game has already ended (won/drawn).
            InvalidMoveError: If the move is invalid:
                             - Out of bounds
                             - Cell already occupied
        """
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move when game is not in progress")

        if not self._board.in_bounds(row, col):
            raise InvalidMoveError(f"Move ({row}, {col}) is out of bounds")

        if not self._board.is_empty(row, col):
            raise InvalidMoveError(f"Cell ({row}, {col}) is already occupied")

        # All validations passed, proceed with move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not toggle _current_player since game has ended
            return

        # Not won, check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            # Do not toggle _current_player since game has ended
            return

        # Game continues, toggle current player
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        Clears the board, history, and resets game state.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the current board state.

        Returns:
            A list of lists representing the current board grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player who is to make the next move.

        Returns:
            The current active player (Player.X or Player.O).
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
            The current game status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has been won.

        Returns:
            The winning player (Player.X or Player.O) if the game was won,
            or None if the game is in progress or ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the move history.

        Returns:
            A shallow copy of the list of moves made in the current game.
        """
        return self._history.copy()