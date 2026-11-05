"""Orchestration engine for the Caro game.

This module implements the core CaroGame class, which manages game state,
validates player moves, and determines wins/draws based on the rules.
"""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for managing Caro game state and logic.

    This class orchestrates the interaction between the board, player turns,
    move validation, and win/draw condition checking.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initializes a new Caro game.

        Args:
            size: The dimension of the square game board. Default is 15.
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

        The method enforces validation precedence:
        1. First checks if the game is over (GameOverError)
        2. Then verifies board bounds (InvalidMoveError)
        3. Then verifies cell is empty (InvalidMoveError)
        4. Finally, makes the move and checks for win/draw

        Args:
            row: The row index where the stone is to be placed.
            col: The column index where the stone is to be placed.

        Raises:
            GameOverError: If the current game status is not IN_PROGRESS.
            InvalidMoveError: If the move is out-of-bounds or the cell is occupied.
        """
        # Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate the cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Execute the move
        self._board.set_cell(row, col, self._current_player)
        
        # Record move in history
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
                # Toggle player for next turn
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Resets the game to its initial state.

        Resets the board to empty, clears history, resets the current player
        to the first player, and sets the game status back to IN_PROGRESS.
        """
        self._board = Board()
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Returns a deep copy of the current board state.

        Useful for observers or external inspection of the current board state.

        Returns:
            A nested list representing the current board state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Returns the current player whose turn it is.

        Returns:
            The current player (Player.X or Player.O).
        """
        return self._current_player

    def status(self) -> Status:
        """Returns the current game status.

        Returns:
            The current game status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Returns the winning player if the game has ended in a win.

        Returns:
            The winning player (Player.X or Player.O) if a win was achieved,
            None if the game is ongoing or ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Returns a shallow copy of the move history.

        The returned list can be used to inspect past moves without modifying
        the internal state.

        Returns:
            The list of all moves made in the current game.
        """
        return self._history[:]