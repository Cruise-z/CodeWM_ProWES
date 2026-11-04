"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Orchestrates the Caro game state machine and rules.

    Manages the game board, player turns, move validation, win/draw detection,
    and game history. Provides a clean API for interacting with the game state.
    """

    def __init__(
        self, size: int = 15, first_player: Player = Player.X
    ) -> None:
        """Initialize a new Caro game.

        Args:
            size: The dimension of the square board. Defaults to 15.
            first_player: The player who starts the game. Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified position.

        Enforces strict validation precedence:
        1. First, check if the game is over. If so, raise GameOverError.
        2. Then check if the move coordinates are within bounds.
        3. Then check if the target cell is empty.
        4. If all validations pass, update the board, record the move, and
           check for win/draw conditions.

        Args:
            row: The row index of the move.
            col: The column index of the move.

        Raises:
            GameOverError: If the game has already ended (win or draw).
            InvalidMoveError: If the move coordinates are out of bounds
                              or the target cell is not empty.
        """
        # Step 1: Check if the game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Validate board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Step 4: Make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not toggle player; game is over
            return

        # Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # No win or draw: toggle player and continue
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        Clears the board, resets the game history, sets the status back to
        IN_PROGRESS, removes any winner information, and restores the first
        player as the current player.
        """
        self._board = Board(self._board._size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get the current board state as a matrix.

        Returns:
            A deep copy of the board state represented as a 2D list of Players
            or None values.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player who is currently making a move.

        Returns:
            The Player who should make the next move.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
            The current GameStatus indicating whether the game is in progress,
            won by X, won by O, or drawn.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner of the game if it has ended.

        Returns:
            The Player who won the game (X or O), or None if the game is still
            in progress or ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of moves made in the game.

        Returns:
            A list of Move objects representing all the moves made in the game
            so far. This list is a shallow copy and should not be mutated by
            external callers.
        """
        return self._history.copy()