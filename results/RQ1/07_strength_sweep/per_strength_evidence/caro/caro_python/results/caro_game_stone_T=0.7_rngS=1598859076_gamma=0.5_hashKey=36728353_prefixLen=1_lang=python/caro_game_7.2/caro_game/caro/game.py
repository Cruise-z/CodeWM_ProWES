"""Game engine for the Caro game.

This module implements the CaroGame class which orchestrates game logic,
including move validation, turn management, win detection, and state
transitions.
"""

from typing import List, Optional
from .board import Board
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """Engine for playing Caro (Five-in-a-Row) games.

    This class manages the complete game lifecycle including:
    - Game initialization with board and first player
    - Validating moves and managing turns
    - Detecting win conditions and draws
    - Tracking move history
    - Resetting game state
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: Width and height of the square board. Default is 15.
            first_player: Player to start the game. Default is Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Play a move for the current player.

        Args:
            row: Row index (0-based) to place the player.
            col: Column index (0-based) to place the player.

        Raises:
            GameOverError: If the game has already ended (win/draw).
            InvalidMoveError: If the move is invalid (out of bounds or cell occupied).
        """
        # 1) Check if the game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2) Check if the position is in bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3) Check if the position is not occupied
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations pass - proceed with the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # 4) Check for a winning move
        if has_five_or_more(self._board, row, col, self._current_player):
            # Update the winner and status
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not change player because winner is determined
            return

        # 5) Check for a draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # 6) No win or draw - switch to other player
        if self._current_player == Player.X:
            self._current_player = Player.O
        else:
            self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears the board, history, and restores initial game settings.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a copy of the current board state.

        Returns:
             Deep copy (list of list) representing the current board grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player who is to make the next move.

        Returns:
             Player (Player.X or Player.O) whose turn it is.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
             Game status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has ended in win.

        Returns:
             Winning Player (Player.X or Player.O) if the status is X_WON or O_WON;
             None if the status is not a win or the status is DRAW.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the list of moves.

        This returns a copy so callers can inspect history
        without modifying the internal list.

        Returns:
             Shallow copy (list) representing the sequence of moves in the game.
        """
        return self._history.copy()