"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for the Caro game.

    This class manages the game state, including the board, current player,
    game status, and move history. It orchestrates the turn sequence,
    validates moves, detects wins and draws, and handles game resets.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The number of rows and columns in the square board.
                Defaults to 15.
            first_player: The player who starts the game. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move for the current player at the specified coordinates.

        The method follows strict validation precedence:
        1. Check if the game is already over (GameOverError)
        2. Check if coordinates are valid (InvalidMoveError)
        3. Check if cell is occupied (InvalidMoveError)

        On success, the board is updated, the move is added to history,
        and win/draw conditions are checked.

        Args:
            row: The row index where the stone will be placed.
            col: The column index where the stone will be placed.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the coordinates are invalid or the cell is occupied.
        """
        # Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Execute the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Toggle player for next turn
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        The board is cleared, the history is emptied, the current player
        is reset to the first player, and the game status is set back
        to IN_PROGRESS.
        """
        self._board = Board(15)  # Reinitializing with default size
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get the current board state as a matrix.

        Returns:
            A deep copy of the current board representation.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the current player.

        Returns:
            The player (Player.X or Player.O) who is about to make a move.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player, if any.

        Returns:
            The player (Player.X or Player.O) who has won, or None if
            the game is not yet won or is a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of moves made in the current game.

        Returns:
            A shallow copy of the move history list.
        """
        return self._history[:]