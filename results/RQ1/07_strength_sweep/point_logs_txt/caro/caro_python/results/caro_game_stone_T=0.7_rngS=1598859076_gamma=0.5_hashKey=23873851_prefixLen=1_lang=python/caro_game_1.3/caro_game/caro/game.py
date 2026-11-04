"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Orchestrates the Caro game state, moves, and win/draw detection."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The size of the square board. Must be at least 1.
            first_player: The player who starts the game. Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move for the current player at the specified position.

        Validates the move according to the game rules and updates the game state
        accordingly. Raises exceptions if the move is invalid or the game is over.

        Args:
            row: The row index where the move is made.
            col: The column index where the move is made.

        Raises:
            GameOverError: If the game has already ended (win or draw).
            InvalidMoveError: If the move is out-of-bounds or the cell is occupied.
        """
        # Step 1: Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed, proceed with move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine winner and set status
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not toggle player since game has ended
        else:
            # Check for draw
            if self._board.is_full():
                self._status = Status.DRAW
            else:
                # Toggle player for next turn
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        Clears the board, resets the move history, and sets the game status back
        to IN_PROGRESS. The first player remains unchanged.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the board grid as a list of lists.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The current player (Player.X or Player.O).
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
            The current game status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner of the game, if any.

        Returns:
            The winning player (Player.X or Player.O), or None if the game
            is still in progress or ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the move history of the game.

        Returns:
            A list of Move objects representing all moves made so far.
        """
        return self._history.copy()