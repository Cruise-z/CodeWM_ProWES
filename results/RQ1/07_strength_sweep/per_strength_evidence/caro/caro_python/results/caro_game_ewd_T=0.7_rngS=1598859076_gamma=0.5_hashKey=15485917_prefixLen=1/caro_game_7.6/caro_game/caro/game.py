"""Orchestration engine for the Caro game.

This module implements the core CaroGame class, which manages game state
transitions, move validation, and win/draw detection. It orchestrates the
board, rules, and move history to provide a complete game experience.
"""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine managing game state and logic."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initializes a new CaroGame with default parameters.

        Args:
            size (int): The dimension of the square board (size x size). Defaults to 15.
            first_player (Player): The player who starts the game. Defaults to Player.X.
        """
        self._board: Board = Board(size=size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Executes a move by the current player at the specified position.

        The method follows strict validation precedence:
        1. First checks game status (must be IN_PROGRESS)
           - Raises GameOverError if game is already over
        2. Then verifies board bounds
           - Raises InvalidMoveError if coordinates exceed board boundaries
        3. Finally verifies cell emptiness
           - Raises InvalidMoveError if cell contains a stone

        On successful execution:
        - Updates the board with current player's stone
        - Records move history
        - Checks win condition with rules engine
          - If win detected: sets appropriate status/winner
          - If no win: continues game
        - Handles game end scenarios (full board leads to draw)

        Args:
            row (int): The board row index where the stone is to be placed
            col (int): The board column index where the stone is to be placed

        Raises:
            GameOverError: If trying to make a move when status is not IN_PROGRESS
            InvalidMoveError: If the specified position is not in bounds or occupied
        """
        # Check if move is allowed
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate board cell empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Execute successful move
        self._board.set_cell(row, col, self._current_player)
        
        # Record move
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win condition using game rules engine
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            # Game ends in a draw
            self._status = Status.DRAW
        else:
            # Toggle player for the next turn
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Resets the game to initial starting state.

        Board is emptied,
        History is reset,
        Winner is set back to None,
        Game status set back to IN_PROGRESS,
        Starting player restored.
        """
        self._board = Board(size=self._board._size)  # Re-instantiate board with original size
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Returns an immutable deep copy of the current board's state.

        Provides read access to the internal board representation without direct
        reference modification. Modifications to returned list will not affect the
        original game board's state.

        Returns:
            List[List[Optional[Player]]]: The current board's state as list of list of players or Nones.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Returns current player.

        The current player is always the one whose move is next.

        Returns:
            The current player (Player.X or Player.O)
        """
        return self._current_player

    def status(self) -> Status:
        """Returns current game status.

        The status can represent ongoing play, victory conditions for players, 
        or a drawn outcome.

        Returns:
            Current game status (Status enums)
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Returns winning player, None if still ongoing, draw, etc.

        The return is meaningful if and only if _status is X_WON or O_WON,
        otherwise returns None to signal game continuation.

        Returns:
            The victorious player (Player), if any; None in case of a win or game still ongoing. 
        """
        return self._winner

    def history(self) -> List[Move]:
        """Returns current move history.

        Provides read access to the recorded moves without direct
        reference modification. Modifications to returned list will not affect the
        original game record's state.

        Returns:
            The recorded moves history, as list of moves with their details.
        """
        return self._history[:]