"""
Orchestration engine for the Caro game.

This module contains the CaroGame class which coordinates the game mechanics,
including move validation, turn handling, win detection, and game state management.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from .board import Board
    from .move import Move
    from .types import Player, Status

from .board import Board
from .move import Move
from .types import Player, Status
from .rules import has_five_or_more
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """
    Orchestration engine for a Caro game.

    This class manages the overall game state including the board,
    player turns, game status, and move history. It enforces game rules
    and handles transitions between game states.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a new CaroGame instance.

        Args:
            size: The dimension of the square board (default is 15).
            first_player: The player to make the first move (default is Player.X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a move at the specified coordinates.

        Args:
            row: The row index where the move is to be made.
            col: The column index where the move is to be made.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is invalid due to boundaries
                              or occupying an already filled cell.
        """
        # Step 1: Check if game has already ended
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Validate boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Validate if cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Step 4: Make the move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Step 5: Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine winner based on current player
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle player since the game has ended
            return

        # Step 6: Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            self._winner = None
            # Game ends here, so no player toggle
            return

        # Step 7: Toggle player and continue
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """
        Reset the game to its initial state.

        This method clears the board, resets the history, winner, and status,
        and restores the starting player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List["Player | None"]]:
        """
        Get a snapshot of the current board state.

        Returns:
            A deep copy of the current game board as a 2D list.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Get the player whose turn it currently is.

        Returns:
            The Player (Player.X or Player.O) whose turn it is.
        """
        return self._current_player

    def status(self) -> Status:
        """
        Get the current status of the game.

        Returns:
            The Status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Player | None:
        """
        Get the winner of the game if it has been won.

        Returns:
            The winning Player (Player.X or Player.O) if the game has been won,
            None otherwise.
        """
        return self._winner

    def history(self) -> List[Move]:
        """
        Get the history of moves made in the current game.

        Returns:
            A shallow copy of the history of Moves in the current game.
        """
        return self._history.copy()