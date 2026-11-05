"""Orchestration engine for the Caro game.

This module implements the core CaroGame class, which manages
the game state, enforces validation precedence, handles turn management,
and determines wins and draws.
"""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for the Caro game.

    This class orchestrates all game-related operations, including
    move validation, state transition, and win/draw condition checking.
    It maintains the current board state and manages player turns according
    to the rules.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initializes a new CaroGame with default parameters.

        Args:
            size: The dimension of the square board (size x size). Must be >= 1.
            first_player: The player who starts the game. Default is Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Attempts to place the current player's stone at the specified position.

        The method follows strict validation precedence:
        1) First checks game status (must be IN_PROGRESS)
           - If game not in progress, raises GameOverError immediately
        2) Then verifies board boundaries
        3) Then verifies cell emptiness
        On successful validation:
        - Places the stone
        - Records move history
        - Checks win condition (with four-directional detection logic)
        - If win detected:
            - Updates status to X_WON or O_WON accordingly
            - Records the winning player
            - Does NOT toggle player (end of game)
        - If no win:
            - Checks if board is full:
                * Yes -> sets DRAW and ends game
                * No  -> toggles player and keeps IN_PROGRESS
        The method modifies the internal state of the game.

        Args:
            row: The zero-based row index where the stone is to be placed
                 (typically between 0 and 14 for a 15x15 board).
            col: The zero-based column index where the stone is to be placed
                 (typically between 0 and 14 for a 15x15 board).

        Raises:
            GameOverError: If attempting to move when status already indicates the game
                          is finished (WINNER or DRAW).
            InvalidMoveError: If the specified position is either
                              - Out-of-board bounds
                              - Already occupied
        """
        # Check if move is allowed
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate empty cell
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Place stone
        self._board.set_cell(row, col, self._current_player)

        # Record move
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check win condition after placing the stone
        win_condition = has_five_or_more(self._board, row, col, self._current_player)

        if win_condition:
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:  # Player.O
                self._status = Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            self._status = Status.DRAW
        else:  
            # Toggle player for the next turn if still IN_PROGRESS
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:  
                self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to initial state.

        Resets the internal state of the game to match a freshly initialized state:
        - Clears the board
        - Clears move history
        - Resets game status
        - Resets winner to None
        - Restores current player to the first player
        """
        self._board = Board()
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Returns an immutable deep copy of the current board layout.

        Provides read access to the current board layout without allowing
        external modifications of the internal state.

        Returns:
            An independent 2D matrix representing the current board
              with player tokens ('X' or 'O') or Nones for empty spaces. 
              Changes to the matrix are safe from affecting inner state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Returns the current player's token ('X' or 'O') who should play next.

        The returned value reflects who has not just made a legal move yet,
        i.e., the one whose turn is upcoming.

        Returns:
            The current player (Player.X or Player.O).
        """
        return self._current_player

    def status(self) -> Status:
        """Returns current game status.

        The status can represent ongoing play, victory of either
        player, or a drawn state.

        Returns:
            The current game status (e.g. IN_PROGRESS, X_WON).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Returns winning player after the game ends, otherwise None.

        When game status equals X_WON or O_WON,
        this returns the Player enum value who achieved victory.
        Otherwise (during play, draw, etc.) None is returned.

        Returns:
            The victorious player (Player.X or Player.O), if any;
              Otherwise (when status equals IN_PROGRESS or DRAW) None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Returns shallow copy of move history.

        Provides read access to the history without external modifications.
        Tests should expect immutability in the underlying data.

        Returns:
            An independent view of the recorded moves list.
        """
        return self._history[:]