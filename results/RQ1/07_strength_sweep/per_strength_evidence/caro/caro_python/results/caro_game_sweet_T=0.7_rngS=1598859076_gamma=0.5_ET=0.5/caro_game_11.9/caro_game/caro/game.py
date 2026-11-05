"""Orchestration logic for the Caro game implementation."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core engine for the Caro game logic.

    Orchestrates game state transitions, move validation precedence,
    turn handling, win/draw detection, and history maintenance.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The dimension of the square board. Defaults to 15.
            first_player: The player to start the game. Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Process a move at the specified location.

        Enforces strict validation precedence:
        1. Check if game is over -> raises GameOverError
        2. Check if coordinates are in bounds -> raises InvalidMoveError
        3. Check if cell is empty -> raises InvalidMoveError
        On success:
        - Places the stone on the board
        - Records the move in history
        - Checks for win condition
        - Handles win/draw state transitions
        - Toggles current player for next turn

        Args:
            row: The row index of the move.
            col: The column index of the move.

        Raises:
            GameOverError: If the game has already ended (WIN/DRAW).
            InvalidMoveError: If the move is invalid (out bounds, occupied).
        """
        # Step 1: Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Validate in bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Validate empty cell
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Process the valid move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not toggle player as game is over
        else:
            # Check for draw
            if self._board.is_full():
                self._status = Status.DRAW
            else:
                # Toggle player for next turn
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        Clears the board, resets history, winner, and game status.
        Restores the first player as the current player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the board grid reflecting current stone placements.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The Player enum representing the current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The Status enum representing the current game state.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner of the game if it has ended in a win.

        Returns:
            The winning Player if the game ended in a win, else None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of all moves made in the game.

        Returns:
            A shallow copy of the history list containing all Move objects.
        """
        return self._history[:]