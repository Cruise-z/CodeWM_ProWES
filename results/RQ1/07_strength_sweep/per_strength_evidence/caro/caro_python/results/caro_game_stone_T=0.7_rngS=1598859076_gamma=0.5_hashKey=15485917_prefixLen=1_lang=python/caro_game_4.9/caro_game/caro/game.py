"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine that orchestrates game state and moves.

    This class manages the game board, player turns, move validation,
    win/draw detection, and game state transitions.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initializes a new Caro game.

        Args:
            size: The dimension of the square board (default is 15).
            first_player: The player who starts the game (default is Player.X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Attempts to place the current player's stone at the specified position.

        The method follows strict validation precedence:
        1. First checks if the game is already over (GameOverError)
        2. Then verifies board bounds (InvalidMoveError)
        3. Then verifies cell is empty (InvalidMoveError)
        4. Finally makes the move and checks for win/draw conditions

        Args:
            row: The row index where the stone is to be placed.
            col: The column index where the stone is to be placed.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is invalid (out of bounds or occupied cell).
        """
        # Check if game is already over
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

        # Check for win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        # Check for draw
        elif self._board.is_full():
            self._status = Status.DRAW
        # Continue playing - toggle player
        else:
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Resets the game to its initial state.

        Clears the board, resets the history, sets the status to IN_PROGRESS,
        clears any winner, and resets the current player to the first player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Returns a deep copy of the current board state.

        Returns:
            A nested list representing the current board state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Returns the player whose turn it currently is.

        Returns:
            The current player (Player.X or Player.O).
        """
        return self._current_player

    def status(self) -> Status:
        """Returns the current status of the game.

        Returns:
            The current game status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Returns the winning player if the game has ended in a win.

        Returns:
            The winning player (Player.X or Player.O) if a win condition is met,
            None if the game is still in progress or ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Returns a shallow copy of the move history.

        Returns:
            A list of moves representing the game history.
        """
        return self._history[:]