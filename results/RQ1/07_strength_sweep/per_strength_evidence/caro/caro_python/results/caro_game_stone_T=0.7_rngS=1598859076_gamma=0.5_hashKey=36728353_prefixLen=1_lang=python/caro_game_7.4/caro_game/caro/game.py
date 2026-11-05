"""CaroGame engine implementing the core game logic and state orchestration.

This module contains the CaroGame class which orchestrates game turns,
validates moves according to defined precedence, detects wins/draws,
and manages the game lifecycle including resets.
"""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Engine class managing the Caro game state and logic.

    This class encapsulates all aspects of the Caro game: keeping track of
    board state, turn management, win detection, and resetting to initial state.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The size of the square board (default 15).
            first_player: Which player starts (default Player.X).
        """
        self._board = Board(size)
        self._first_player = first_player
        self._current_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Play a move for the current player at the specified coordinates.

        Validation follows strict precedence:
        1. If status != IN_PROGRESS: raise GameOverError before other checks
        2. If not board.in_bounds(): raise InvalidMoveError
        3. If not board.is_empty(): raise InvalidMoveError
        On successful placement:
        - Record the move in history
        - Check for a winning position
        - Update game state (winner, draw, or player switch)

        Args:
            row: Row index (0-based).
            col: Column index (0-based).

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is invalid (out of bounds or occupied).
        """
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        if has_five_or_more(self._board, row, col, self._current_player):
            # Win detected
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not change player in win case
        elif self._board.is_full():
            # Game ends in draw
            self._status = Status.DRAW
        else:
            # Game continues; switch player
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears the board, history, and restores initial game settings:
        - Reset board to empty state
        - Clear move history
        - Reset status to IN_PROGRESS
        - Reset winner to None
        - Restore current player to first_player
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Retrieve a deep copy of the current board.

        Returns:
            A two dimensional list representing the current board state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieve the player who is to make the next move.

        Returns:
            The active player (Player.X or Player.O).
        """
        return self._current_player

    def status(self) -> Status:
        """Retrieve the current status of the game.

        Returns:
            One of the Status enum values (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieve the winner if the game has ended in a win.

        Returns:
            Winning Player (Player.X or Player.O) if the status is X_WON or O_WON,
            None if the status is not a win.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve the list of moves executed so far.

        Returns:
            A shallow copy of the list of moves (as Move objects).
        """
        return self._history.copy()