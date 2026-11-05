"""Orchestration engine for the Caro game.

This module implements the core CaroGame class, which manages game state,
validates player moves, and enforces win/draw logic based on the rules.
"""

from typing import List, Optional
from caro.board import Board
from caro.move import Move
from caro.types import Player, Status
from caro.errors import InvalidMoveError, GameOverError
from caro.rules import has_five_or_more


class CaroGame:
    """Core game engine for the Caro (Five-in-a-Row) game.

    This class manages board updates, player turns, game status, and win/draw conditions.
    It ensures valid gameplay by implementing strict move validation precedence.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a new Caro game.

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
        """
        Execute a move by the current player at the specified coordinates.

        The method follows strict validation precedence:
        1. Check if game is already over (GameOverError)
        2. Check if coordinates are valid (InvalidMoveError)
        3. Check if cell is occupied (InvalidMoveError)
        
        On successful execution:
        - Places the stone at (row, col)
        - Updates game history
        - Checks for win condition
        - Updates status and winner if needed
        - Otherwise toggles player for the next turn

        Args:
            row: The row coordinate where the stone will be placed.
            col: The column coordinate where the stone will be placed.

        Raises:
            GameOverError: If the current game status is not IN_PROGRESS.
            InvalidMoveError: If the coordinates are invalid or cell is occupied.
        """
        # Check if the game has ended
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate coordinates
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate if cell is occupied
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Execute valid move
        self._board.set_cell(row, col, self._current_player)
        
        # Register move in history
        current_move = Move(row, col, self._current_player)
        self._history.append(current_move)
        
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
        # Continue game - no win or draw
        else:
            # Toggle player for the next turn
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """
        Reset the game to initial state.

        Resets the board to empty, clears history, sets game status
        to IN_PROGRESS, and resets the current player to the first player.
        """
        self._board = Board(len(self._board._grid))  # Re-instantiate with original size
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """
        Return a deep copy of the current board's state.

        Return:
            Two-dimensional list representing the current board layout.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Return the current player.

        Return:
            The active player for the next move.
        """
        return self._current_player

    def status(self) -> Status:
        """
        Return the current game status.

        Return:
            The current State (e.g. IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """
        Return the winning player if any.

        Return:
            The victorious player if a win condition has been reached,
             or None otherwise.
        """
        return self._winner

    def history(self) -> List[Move]:
        """
        Return a shallow copy of the history.

         Return:
             List of all Move Objects made during gameplay.
        """
        return self._history[:]