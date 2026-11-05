"""Orchestration module for the Caro game logic."""

from typing import List
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Main game engine for Caro game.

    Manages state transitions, move validation, win/draw detection,
    and history tracking.
    """

    def __init__(
        self,
        size: int = 15,
        first_player: Player = Player.X
    ) -> None:
        """Initialize a new Caro game.

        Args:
            size: The width/height of the square game board. Must be >= 1.
            first_player: Which player starts the game. Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified coordinates.

        Args:
            row: The zero-indexed row coordinate where the move is placed.
            col: The zero-indexed column coordinate where the move is placed.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the position is out of bounds or occupied.
        """
        # Validate: Game must be in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate: Position is within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate: Cell is unoccupied
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Apply move: Update board and history
        self._board.set_cell(row, col, self._current_player)
        self._history.append(Move(row, col, self._current_player))

        # Detect win: Check if this move caused a player to win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Set game status and winner
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            # All cells filled: game ends in a draw
            self._status = Status.DRAW
        else:
            # Continue game with next player
            # Toggle player for next move if game continues
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears all moves, resets the board, and restores the starting player
        to the original first player. Game status becomes IN_PROGRESS.
        """
        # Reset internal state
        self._board = Board(15)  # Recreate with the default size
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Player]]:
        """Return the current state of the game board.

        Returns:
            A nested list representing current state of the grid.
            Empty cells are represented as None.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Return the player whose turn it currently is.

        Returns:
            The current active player (Player.X or Player.O).
        """
        return self._current_player

    def status(self) -> Status:
        """Return the current status of the game.

        Returns:
            The current state of the game:
            Status.IN_PROGRESS, Status.X_WON, Status.O_WON, or Status.DRAW
        """
        return self._status

    def winner(self) -> Player:
        """Return the winning player if game ended with a win.

        Returns:
            The player (Player.X or Player.O) that won the game;
            returns None if game did not end in victory.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Return the history of all moves made in the game.

        Returns:
            A shallow list copy of the Move records made in this match.
        """
        return self._history.copy()