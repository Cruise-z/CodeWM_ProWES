"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine that orchestrates game state and moves."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The dimension of the square board (size x size). Must be >= 1.
            first_player: The player who starts the game. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move for the current player at the specified position.

        The method follows strict validation precedence:
        1. Check if the game is already over, raise GameOverError if so
        2. Check if position is within bounds
        3. Check if position is not occupied
        4. If validation passes, make the move:
           - Place stone on the board
           - Record move in history
           - Check for win condition
           - If win, set status and winner, don't toggle player
           - If no win, check if board is full and set draw if needed
           - Otherwise toggle player for next turn

        Args:
            row: The row index where the stone is to be placed (0-based)
            col: The column index where the stone is to be placed (0-based)

        Raises:
            GameOverError: If the game status is not IN_PROGRESS
            InvalidMoveError: If the move is not valid according to game rules
        """
        # 1. Check if game is over before other validation
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2. Check if position is within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3. Check if position is not occupied
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # 4. All validations passed - proceed to make the move
        self._board.set_cell(row, col, self._current_player)
        self._history.append(Move(row, col, self._current_player))

        # Check for win condition after the move
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Toggle player for the next turn if game isn't finished
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to initial state.

        Resets the board to empty state with all cells set to None,
        clears history, resets winner to None, status to IN_PROGRESS,
        and current player to the first player of the game.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get the current board state as a matrix.

        Returns:
            Deep copy of the internal board representation.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the current player.

        Returns:
            The player who is currently active in the game (Player.X or Player.O).
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current status of the game (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player, if any.

        Returns:
            The player who has won (Player.X or Player.O), or None if still in progress
            or if it's a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of moves made so far.

        Returns:
            A shallow copy of the history list of moves made.
        """
        return self._history[:]