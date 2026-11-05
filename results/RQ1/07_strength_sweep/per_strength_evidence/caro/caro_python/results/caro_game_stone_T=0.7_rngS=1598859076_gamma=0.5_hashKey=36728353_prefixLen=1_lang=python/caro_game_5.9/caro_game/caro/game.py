"""Game engine for Caro (Gomoku) implementation.

This module implements the CaroGame class which orchestrates game logic,
including move validation, turn management, win detection, and state
transitions. The engine enforces game rules and maintains game state.
"""

from typing import List, Optional, cast

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for Caro (Gomoku) implementation.

    This class manages the complete game lifecycle, handling player turns,
    move validation, win detection, and state transitions according to
    standard Caro game rules.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: Board size (default 15 for standard game).
            first_player: Player to start the game (default Player.X).

        Raises:
            ValueError: If board size is less than 1.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move for the current player.

        This method validates the move according to Caro game rules,
        updates board state, checks for wins/draws, and transitions
        game status appropriately.

        Args:
            row: Target row coordinate.
            col: Target column coordinate.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is invalid (out of bounds or occupied).
        """
        # 1) Check if game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2) Check if coordinates are within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3) Check if cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations pass, proceed with move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # 4) Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
                self._winner = Player.X
            else:
                self._status = Status.O_WON
                self._winner = Player.O
            # Do not switch player when game is won
            return

        # 5) Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # 6) No win or draw, switch player
        if self._current_player == Player.X:
            self._current_player = Player.O
        else:
            self._current_player = Player.X

    def reset(self) -> None:
        """Reset game to initial state.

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
            A snapshot of the current board represented as a 2D list
            where None represents an empty cell and Player values
            represent occupied cells.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player who is to make the next move.

        Returns:
            The Player whose turn it currently is.
        """
        return self._current_player

    def status(self) -> Status:
        """Get current status of the game.

        Returns:
            The Status enum value representing current game state.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has ended in victory.

        Returns:
            The Player who won, or None if the game is in progress or ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of all moves made in this game.

        Returns:
            A shallow copy of the list of all Moves made in this game,
            ordered chronologically from earliest to latest.
        """
        return self._history[:]