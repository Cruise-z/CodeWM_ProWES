"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for the Caro game.

    This class orchestrates game state management including:
    - Move validation and execution
    - Win and draw detection
    - Turn management
    - History tracking
    - Game reset functionality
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
        """Executes a move for the current player at the specified position.

        The method enforces validation precedence:
        1. First checks if the game is over (GameOverError)
        2. Then verifies board boundaries (InvalidMoveError)
        3. Then verifies cell emptiness (InvalidMoveError)
        
        On successful execution:
        - Updates the board with player's stone
        - Records the move in history
        - Checks for win condition
        - Updates status and winner if appropriate
        - Toggles current player unless win condition was met
        - Checks for draw if no win

        Args:
            row: The row index where the stone is to be placed.
            col: The column index where the stone is to be placed.

        Raises:
            GameOverError: If the game has already ended (win or draw).
            InvalidMoveError: If the move is invalid (out of bounds or occupied cell).
        """
        # Check if game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate move boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate move cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Execute valid move
        self._board.set_cell(row, col, self._current_player)
        self._history.append(Move(row, col, self._current_player))

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        else:
            # Check for draw
            if self._board.is_full():
                self._status = Status.DRAW
            else:
                # Toggle player for next move
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Resets the game to its initial state.

        Clears the board, resets history, sets the current player back
        to the first player, and resets game status to IN_PROGRESS.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Returns a deep copy of the current board state.

        Returns:
            A 2D list representing the current board state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Returns the current player.

        Returns:
            The player whose turn it currently is.
        """
        return self._current_player

    def status(self) -> Status:
        """Returns the current game status.

        Returns:
            The current status of the game (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Returns the winning player, if any.

        Returns:
            The player who won the game, or None if the game is still in progress
            or ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Returns a shallow copy of the move history.

        Returns:
            A list of all moves made in the current game.
        """
        return self._history[:]