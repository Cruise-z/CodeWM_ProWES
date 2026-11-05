"""Engine implementation for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for Caro.

    Orchestrates game state transitions, validation precedence,
    board updates, win/draw detection, and reset functionality.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The dimension of the square board. Default is 15.
            first_player: The player who goes first. Default is Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move for the current player at the specified coordinates.

        Validation follows strict precedence:
        1. Check if the game is already over (raise GameOverError if so)
        2. Validate bounds (raise InvalidMoveError if not in bounds)
        3. Validate emptiness (raise InvalidMoveError if cell is not empty)

        If valid:
        - Place the player's stone at the position
        - Record the move in history
        - Check for a winning condition
        - Update game status or proceed to next player

        Args:
            row: The row coordinate to make the move.
            col: The column coordinate to make the move.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is invalid (out of bounds or occupied).
        """
        # Step 1: Check if the game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move in a completed game")

        # Step 2: Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError(f"Move ({row}, {col}) is out of bounds for a {self._board.size}x{self._board.size} board")

        # Step 3: Validate emptiness
        if not self._board.is_empty(row, col):
            raise InvalidMoveError(f"Cannot place player {self._current_player.value} at ({row}, {col}): cell is not empty")

        # All validations passed, now execute the move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for a win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Winner is determined, update status and winner
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not toggle _current_player; winner holds
        else:
            # Not a winning move, check for a draw
            if self._board.is_full():
                self._status = Status.DRAW
                self._winner = None
            else:
                # Game continues; switch to other player
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        Clears the board, history, and resets game status to IN_PROGRESS.
        Restores the starting player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the current board state.

        Returns:
            A new 2D list representing the board's current state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player who is currently making a move.

        Returns:
            The Player (X or O) whose turn it is.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
            The Status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has ended in a win.

        Returns:
            The winning Player (X or O) if the game was won; None otherwise.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the move history.

        Returns:
            A shallow copy of the list of moves made in the game so far.
        """
        return self._history[:]