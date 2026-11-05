"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Main engine for managing Caro game state and rules.

    This class orchestrates the game lifecycle including:
    - Validating moves according to priority
    - Updating board state
    - Detecting wins and draws
    - Managing player turns and game history
    - Resetting the game to initial conditions

    Attributes:
        _board: The game board representing current state
        _current_player: The player whose turn it is
        _first_player: The player who starts the game
        _status: Current game status (IN_PROGRESS, X_WON, O_WON, DRAW)
        _winner: The winning player, if any; None otherwise
        _history: Sequence of completed moves
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The dimension of the square board. Default is 15.
            first_player: The player to begin the game. Default is Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move for the current player at the specified position.

        Args:
            row: The row index of the intended move.
            col: The column index of the intended move.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is invalid:
                - Out of bounds
                - Cell is occupied
        """
        # Check if game is over before proceeding with any validation
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Check if the position is within the board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Check if the position is available
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed, proceed with move execution
        self._board.set_cell(row, col, self._current_player)

        # Record this move in history
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check if this move caused a win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Set the winner and status
            self._winner = self._current_player
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            # Do not change _current_player as the game has ended
            return

        # If no win, check if the board is now full, resulting in a draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # If neither win nor draw, proceed with normal turn toggle
        self._current_player = Player.O if self._current_player == Player.X else Player.X
        self._status = Status.IN_PROGRESS

    def reset(self) -> None:
        """Reset the game to initial conditions.

        Clears the board, resets history, and restores original starting conditions.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state as a 2D list.

        Returns:
            A deep copy of the current board grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it is currently.

        Returns:
            The Player (X or O) whose turn it is.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The Status enumeration indicating the current game phase.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player, if the game has concluded.

        Returns:
            The winning player (X or O) if the game ended with a win,
            otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the recorded moves so far.

        Returns:
            A shallow copy of the list containing all moves played.
        """
        return self._history[:]