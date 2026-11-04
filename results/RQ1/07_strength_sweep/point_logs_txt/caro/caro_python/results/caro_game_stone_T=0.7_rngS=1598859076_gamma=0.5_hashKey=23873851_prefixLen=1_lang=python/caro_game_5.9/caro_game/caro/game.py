"""Orchestration engine for the Caro game."""

from typing import List, Optional, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.move import Move
    from caro.types import Player, Status

from caro.board import Board
from caro.move import Move
from caro.types import Player, Status
from caro.rules import has_five_or_more
from caro.errors import InvalidMoveError, GameOverError


class CaroGame:
    """Orchestrates the Caro game state, moves, and win conditions.

    The game follows these rules:
    - Players take turns placing marks (X or O) on a 15x15 grid
    - The first to place 5 or more stones in a line (horizontally,
      vertically, or diagonally) wins
    - The game ends in a draw if the board fills without a winner
    """

    def __init__(
        self, size: int = 15, first_player: Player = Player.X
    ) -> None:
        """Initialize the CaroGame with a specified board size and first player.

        Args:
            size: The size of the square board (default is 15).
            first_player: The player who starts the game (default is X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move by the current player.

        Validates the move against game state and board constraints.
        Updates the game state accordingly (win, draw, or next player).

        Raises:
            GameOverError: When trying to move after the game has ended.
            InvalidMoveError: When the move is invalid (out-of-bounds or
                             cell already occupied).
        """
        # Step 1: Validate that the game is still in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Validate board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed, proceed with move execution
        # Place the player's mark on the board
        self._board.set_cell(row, col, self._current_player)

        # Record this move in history
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine the winner based on the current player
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            # Board is full and no win detected, it's a draw
            self._status = Status.DRAW
        else:
            # Continue playing, switch players
            self._current_player = (
                Player.O if self._current_player == Player.X else Player.X
            )

    def reset(self) -> None:
        """Reset the game state to its initial configuration.

        This clears the board, resets the move history, sets the status
        back to IN_PROGRESS, removes any winner, and resets the current
        player to the original first player.
        """
        # Re-initialize board to clear state
        self._board = Board(self._board.size)
        # Clear history
        self._history = []
        # Reset game state
        self._status = Status.IN_PROGRESS
        self._winner = None
        # Restore starting player
        self._current_player = self._first_player

    def board(self) -> List[List[Optional["Player"]]]:
        """Retrieve a snapshot of the current board state.

        Returns:
            A deep copy of the current game board as a list-of-lists.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieve the player whose turn it currently is.

        Returns:
            The Player (X or O) who is to move next.
        """
        return self._current_player

    def status(self) -> Status:
        """Retrieve the current status of the game.

        Returns:
            Status indicating whether the game is in progress, won by X,
            won by O, or drawn.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieve the player who won the game, if applicable.

        Returns:
            Player who won the game, or None if the game is a draw or
            is still in progress.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve a list of all moves made in this game.

        Returns:
            A shallow copy of all the move records made in this session.
        """
        return self._history.copy()