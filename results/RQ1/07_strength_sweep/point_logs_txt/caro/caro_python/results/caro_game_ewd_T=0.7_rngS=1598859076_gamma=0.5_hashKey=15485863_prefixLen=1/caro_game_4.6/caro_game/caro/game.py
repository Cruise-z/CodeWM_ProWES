"""Orchestration module for the Caro game logic."""

from typing import List, Optional
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Main engine for managing Caro game state and transitions."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The width and height of the square board. Must be >= 1.
            first_player: The player who starts the game. Defaults to Player.X.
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

        On success:
        - Update board with the new player move
        - Add move to history
        - Check for win condition
        - If win, set appropriate status and winner, do not toggle player
        - Else if board.is_full(), set status to DRAW
        - Else toggle player and leave status IN_PROGRESS

        Args:
            row: The row coordinate where the move is made
            col: The column coordinate where the move is made

        Raises:
            GameOverError: If the game has already ended (win/draw)
            InvalidMoveError: If the move is out of bounds or on an occupied cell
        """
        # 1) Check game status
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2) Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3) Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed; make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine win status
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            # Board is full, game ends in a draw
            self._status = Status.DRAW
        else:
            # Continue game; toggle player
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears the board, resets history, winner, and status
        to the initial game configuration.
        """
        # Reset the board and history
        self._board = Board(self._board.size)
        self._history.clear()
        # Reset game status
        self._status = Status.IN_PROGRESS
        self._winner = None
        # Reset current player to first player
        self._current_player = self._first_player

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A new list of lists representing the board state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it is.

        Returns:
            The current active player (Player.X or Player.O).
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
            The current game status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner of the game if there is one.

        Returns:
            The winner Player (X or O), or None if game is still in progress or ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the move history.

        Returns:
            A shallow copy of the list of Move objects representing game history.
        """
        return self._history.copy()