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
            size: The size of the square board (default is 15).
            first_player: The player who goes first (default is X).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move for the current player at the specified position.

        Validation follows strict precedence:
        1) If status != IN_PROGRESS: raise GameOverError before any other checks
        2) If not board.in_bounds(row, col): raise InvalidMoveError
        3) If not board.is_empty(row, col): raise InvalidMoveError

        On successful move:
        - Updates board with new stone
        - Appends Move to history
        - Checks for win condition
        - Updates status and winner if won
        - Otherwise checks for draw or toggles current player

        Args:
            row: The row index where the player wants to place their stone.
            col: The column index where the player wants to place their stone.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is invalid (out of bounds or occupied).
        """
        # Step 1: Check if game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Validate empty cell
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed - proceed with move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Update game state for win
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle player - game is over
        else:
            # Not a winning move - check for draw
            if self._board.is_full():
                self._status = Status.DRAW
                self._winner = None
            else:
                # Game continues - toggle current player
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        Clears the board, history, and resets game status to IN_PROGRESS.
        Restores the current player to the first player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the current board state.

        Returns:
            A 2D list representing the current state of the board.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player who is currently making a move.

        Returns:
            The current player (Player.X or Player.O).
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
            The current game status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner of the game if it has ended in a win.

        Returns:
            The winning player (Player.X or Player.O) if the game was won;
            None otherwise.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the move history.

        Returns:
            A list of all Moves made during the game.
        """
        return self._history[:]