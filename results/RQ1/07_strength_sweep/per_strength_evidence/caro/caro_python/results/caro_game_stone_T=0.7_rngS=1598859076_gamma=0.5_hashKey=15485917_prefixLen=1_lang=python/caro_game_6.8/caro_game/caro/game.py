"""Orchestration engine for the Caro game.

This module implements the CaroGame class, which orchestrates the game
state, validation precedence, move application, win/draw detection, and
reset behavior according to the specified rules.
"""

from typing import List, Optional
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Core game engine for the Caro game.

    This class manages the game state, handles move validation and application,
    detects wins and draws, and provides access to the current board and game info.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new CaroGame.

        Args:
            size: The dimension of the square board (default is 15)
            first_player: The player who starts the game (default is Player.X)
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move for the current player at the specified coordinates.

        The method follows strict validation precedence:
        1. Check if game is over (raise GameOverError if so)
        2. Check if move is within board boundaries (raise InvalidMoveError if not)
        3. Check if cell is empty (raise InvalidMoveError if not)
        4. Update board with player's stone
        5. Check for win condition
        6. Check for draw condition
        7. Toggle current player if game still in progress

        Args:
            row: The row index where the stone is to be placed
            col: The column index where the stone is to be placed

        Raises:
            GameOverError: If the game has already ended (won or drawn)
            InvalidMoveError: If the move is out-of-bounds or occupies an existing stone
        """
        # 1. Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2. Check if move is within board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3. Check if cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # 4. Update board with player's stone
        self._board.set_cell(row, col, self._current_player)

        # 5. Check for win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        else:
            # 6. Check for draw condition
            if self._board.is_full():
                self._status = Status.DRAW
            else:
                # 7. Toggle current player if game still in progress
                self._current_player = Player.O if self._current_player == Player.X else Player.X

        # 8. Add move to history
        self._history.append(Move(row, col, self._current_player))

    def reset(self) -> None:
        """Reset the game to its initial state.

        Resets the board to empty, clears history, sets the status back to IN_PROGRESS,
        clears any winner, and resets the current player to the first player.
        """
        self._board = Board(len(self._board._grid))  # Reinitializes with original size
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get the current board state as a matrix.

        Returns:
            A deep copy of the current board represented as a 2D list
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the current player.

        Returns:
            The player whose turn it currently is
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current status of the game (IN_PROGRESS, X_WON, O_WON, DRAW)
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player if the game has ended in a win.

        Returns:
            The winning player if the game status is X_WON or O_WON, None otherwise
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of all moves made in the current game.

        Returns:
            A shallow copy of the history list containing Move objects
        """
        return self._history[:]