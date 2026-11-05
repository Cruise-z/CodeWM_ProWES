"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for the Caro game.

    This class manages the game state, enforces turn logic,
    validates moves, detects wins, and handles game resets.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new CaroGame.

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
        """Execute a move for the current player at the specified position.

        The method follows strict validation precedence:
        1. Check if the game is already over (GameOverError before other checks)
        2. Check if position is within bounds
        3. Check if position is empty
        On success, the move is recorded, the board updated, and win/draw logic applied.

        Args:
            row: The row index where the stone is to be placed (0-based).
            col: The column index where the stone is to be placed (0-based).

        Raises:
            GameOverError: If the game status is not IN_PROGRESS.
            InvalidMoveError: If the move is out-of-bounds or onto an occupied cell.
        """
        # 1. Check if game is over before performing any other validation
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2. Check if position is within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3. Check if position is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # On valid move: update the board
        self._board.set_cell(row, col, self._current_player)

        # Record the move
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            # Set the appropriate win status
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not toggle player after win - game ends here
        elif self._board.is_full():
            # Game ends in a draw if board is full and no win detected
            self._status = Status.DRAW
        else:
            # Toggle player for the next move
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        Resets the board to empty state (all None), clears history, sets the
        status back to IN_PROGRESS, and resets the current player to the first
        player of the match.

        The first player is maintained even after reset; if you want to switch
        starting players, you would create a new game instance.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get the current board state as a matrix.

        Returns:
            A deep copy of the current board's state as a 2D list.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the current player.

        Returns:
            The player (Player.X or Player.O) whose turn it currently is.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current status (Status.IN_PROGRESS, Status.X_WON, etc.)
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player, if any.

        Returns:
            The winning player (Player.X or Player.O) if a win was achieved;
            None if the game is not yet won (or it was a draw).
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of moves.

        Returns:
            A shallow copy of the history list, containing Move objects.
        """
        return self._history[:]