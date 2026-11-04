"""Orchestration engine for the Caro game."""

from typing import List, NoReturn

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Orchestrates the Caro game state, including move validation, win detection, and game flow."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The width and height of the square board. Must be >= 1.
            first_player: The player who starts the game.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Process a move by the current player.

        Validates the move according to game rules and updates state accordingly.
        Raises exceptions for invalid moves or after game completion.

        Args:
            row: The row index where the move is made.
            col: The column index where the move is made.

        Raises:
            GameOverError: If the game has already ended (win or draw).
            InvalidMoveError: If the move is out-of-bounds or occupies a non-empty cell.
        """
        # Step 1: Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Validate empty cell
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Step 4: Make move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Step 5: Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine winner based on current player
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not toggle player after win
            return

        # Step 6: Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            # Do not toggle player after draw
            return

        # Step 7: Toggle player for next turn
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        Clears the board, resets game state, and restores original first player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Player | None]]:
        """Get the current board state.

        Returns:
            A deep copy of the board state as a 2D list.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The current active Player enum.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current Status enum representing the game state.
        """
        return self._status

    def winner(self) -> Player | None:
        """Get the winning player if the game has ended in a win.

        Returns:
            Player enum representing the winner, or None if the game is in progress or ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the move history for the current game.

        Returns:
            A shallow copy of the list of Move objects representing all moves made so far.
        """
        return self._history.copy()