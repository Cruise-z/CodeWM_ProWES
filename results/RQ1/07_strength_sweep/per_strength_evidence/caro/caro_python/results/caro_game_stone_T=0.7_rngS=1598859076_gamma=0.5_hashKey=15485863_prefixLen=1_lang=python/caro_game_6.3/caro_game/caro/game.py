"""Orchestration engine for the Caro game implementing core game logic."""

from typing import List, Optional
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """The core game engine that manages state, validates moves, and enforces rules."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The width and height of the square board. Must be >= 1.
            first_player: The player who goes first. Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified coordinates.

        Validation order is strictly enforced:
        1) If status != IN_PROGRESS: raise GameOverError before any other check
        2) If not board.in_bounds(row, col): raise InvalidMoveError
        3) If not board.is_empty(row, col): raise InvalidMoveError
        On success: board.set_cell(row, col, _current_player), 
        append Move to history, check for win/draw, update game state.

        Args:
            row: The row coordinate where the move is to be made.
            col: The column coordinate where the move is to be made.

        Raises:
            GameOverError: If the game has already ended (win or draw).
            InvalidMoveError: If the move is out of bounds or occupied.
        """
        # Validate: Game must be in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate: Move must be within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate: Cell must be empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed, make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for a win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Set win status and winner
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        else:
            # Not a win, check for a draw
            if self._board.is_full():
                self._status = Status.DRAW
                self._winner = None
            else:
                # Continue game, toggle player
                if self._current_player == Player.X:
                    self._current_player = Player.O
                else:
                    self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        Resets:
        - Board to empty
        - History to empty
        - Status to IN_PROGRESS
        - Winner to None
        - Current player to first player
        """
        # Reset the board
        self._board = Board(15)  # Using default size
        # Clear the history
        self._history.clear()
        # Reset game status
        self._status = Status.IN_PROGRESS
        # Reset winner
        self._winner = None
        # Reset current player
        self._current_player = self._first_player

    def board(self) -> List[List[Player | None]]:
        """Return the current state of the board.

        Returns:
            A snapshot of the board represented as a 2D list of Players or None.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Return the player whose turn it currently is.

        Returns:
            The current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """Return the current status of the game.

        Returns:
            The current Status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Return the winning player if game has ended in victory.

        Returns:
            The winner Player if game status is X_WON or O_WON, else None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Return the history of all moves made in the game.

        Returns:
            A list containing all moves made during the game.
        """
        return self._history.copy()  # Return a copy to prevent mutation