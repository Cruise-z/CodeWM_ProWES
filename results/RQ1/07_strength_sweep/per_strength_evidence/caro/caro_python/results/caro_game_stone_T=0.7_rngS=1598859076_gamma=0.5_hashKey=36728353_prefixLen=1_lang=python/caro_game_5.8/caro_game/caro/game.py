"""Game engine for the Caro game.

This module implements the CaroGame class which orchestrates game logic,
including move validation, turn management, win detection, and state
transitions. The engine maintains the board, players, and game history.
"""

from typing import List, Optional, cast

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Engine for the Caro game logic.

    This class manages the game lifecycle, validating moves, updating
    board state, detecting wins and draws, and managing the current player.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: Board size (default 15).
            first_player: Player to start (default X).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move for the current player.

        Args:
            row: Row index (0-based) to place the stone.
            col: Column index (0-based) to place the stone.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is invalid (out of bounds
                or cell occupied).
        """
        # 1) Check if the game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2) Check if the move is in bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3) Check if the cell is already occupied
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed, proceed with the move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for a winning move
        if has_five_or_more(self._board, row, col, self._current_player):
            # Win detected
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not change player (game ends here)
        elif self._board.is_full():
            # Game ends in a draw
            self._status = Status.DRAW
            # Do not change player (game ends here)
        else:
            # Game continues, change player
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears the board, history, and restores initial game settings.
        """
        self._board = Board()
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a deep copy view of the current board.

        Returns:
            A matrix representation of the board state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player who is to make the next move.

        Returns:
            The current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
            The status indicating progress, win, or draw.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has ended in a win.

        Returns:
            The winning player, or None if the game hasn't ended in win.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the move history.

        Returns:
            A list of moves representing the game progression.
        """
        return self._history[:]