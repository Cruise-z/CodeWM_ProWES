"""Engine implementation for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for Caro (Gomoku).

    Orchestrates game state, validation, turn management, and win/draw detection.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The size of the square board. Defaults to 15.
            first_player: The player who makes the first move. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move for the current player at the specified coordinates.

        Validation follows strict precedence:
        1. Check if the game is already over (raise GameOverError if so).
        2. Validate coordinates are within board bounds.
        3. Validate the target cell is empty.

        If valid, update the board, record the move, and check for win/draw conditions.
        If a win is detected, update game state appropriately.
        If the board becomes full without a winner, mark as draw.
        Otherwise, switch to the next player.

        Args:
            row: The row coordinate of the move.
            col: The column coordinate of the move.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move coordinates are invalid or the cell is occupied.
        """
        # Step 1: Check if the game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Validate coordinates are within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Validate the cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed, proceed with the move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not toggle player: game is over
            return

        # Check for draw condition (board full)
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # No win or draw, toggle player and continue
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        Clears the board, history, and resets game status and winner.
        Restores the starting player.
        """
        self._board = Board()
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the board grid as a 2D list of Players or None.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player who is currently making a move.

        Returns:
            The current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current game status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has ended in a win.

        Returns:
            The winning player if the status is X_WON or O_WON; otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the move history.

        Returns:
            A shallow copy of the list of moves made in the game.
        """
        return self._history.copy()