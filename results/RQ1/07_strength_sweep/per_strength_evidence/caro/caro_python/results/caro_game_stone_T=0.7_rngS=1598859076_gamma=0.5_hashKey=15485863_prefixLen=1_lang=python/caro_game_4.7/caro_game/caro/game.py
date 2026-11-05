"""Orchestration engine for the Caro game."""

from typing import List, Optional
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Main game engine that coordinates moves, validates actions, and manages state.

    The game follows these rules:
    - Players take turns placing stones (X starts first by default)
    - A win occurs when a player gets 5 or more stones in a row (horizontally,
      vertically, or diagonally)
    - A draw occurs when the board is completely full with no winner
    - Once a game ends (win or draw), no further moves are allowed
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The width and height of the square board. Must be >= 1.
            first_player: Which player starts first. Defaults to Player.X.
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
        1) If status != IN_PROGRESS: raise GameOverError before any other checks
        2) If not board.in_bounds(row, col): raise InvalidMoveError
        3) If not board.is_empty(row, col): raise InvalidMoveError

        On success:
        - Record the move in history
        - Place the stone on the board
        - Check for a win: if found, update status and winner, do not toggle player
        - Else if board.is_full(): set status to DRAW
        - Else toggle player to continue game

        Args:
            row: The row coordinate where the move is to be placed.
            col: The column coordinate where the move is to be placed.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is out of bounds or the cell is occupied.
        """
        # Validate: Game must still be in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate: Move must be within board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate: Cell must be empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed: place stone
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for a win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine win status and winner
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not toggle player since game is now over
        elif self._board.is_full():
            # Board is full but no winner: game is a draw
            self._status = Status.DRAW
        else:
            # Continue game: toggle player
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears the board, resets the history, and restores the starting player.
        Game status becomes IN_PROGRESS.
        """
        # Reset the board to empty
        self._board = Board(self._board.size)
        # Clear the history
        self._history.clear()
        # Reset game status and winner
        self._status = Status.IN_PROGRESS
        self._winner = None
        # Reset current player to first player
        self._current_player = self._first_player

    def board(self) -> List[List[Player | None]]:
        """Return a snapshot of the current board state.

        Returns:
            A 2D list representing the current state of the board.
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
            The current game status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Return the winning player if the game has ended in a win.

        Returns:
            The winner Player if game ended with a win, otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Return the history of all moves made in the game.

        Returns:
            A list of Move records representing previous moves.
        """
        return self._history.copy()  # Return a copy to prevent mutation