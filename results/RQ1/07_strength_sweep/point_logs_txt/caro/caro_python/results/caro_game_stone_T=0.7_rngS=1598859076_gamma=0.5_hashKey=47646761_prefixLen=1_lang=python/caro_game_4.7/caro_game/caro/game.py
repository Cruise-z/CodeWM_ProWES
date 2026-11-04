"""
Orchestration engine for the Caro game.

This module contains the CaroGame class which coordinates the game mechanics,
including move validation, turn management, win/draw detection, and game state
transitions.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    # This is only for type checking purposes
    from .board import Board
    from .move import Move
    from .types import Player, Status

from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """
    Represents the Caro game orchestration engine.

    This class manages the game state, including the board, current player,
    game status, and move history. It enforces game rules and handles state
    transitions.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a new CaroGame instance.

        Args:
            size: The size of the square board (defaults to 15).
            first_player: The player to start the game (defaults to Player.X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a move for the current player at the specified coordinates.

        Args:
            row: The row index where the player wants to place their stone.
            col: The column index where the player wants to place their stone.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is invalid (out of bounds or
                              occupies an already filled cell).

        Note:
            After a successful move, if a player wins, their player enum is
            stored in the _winner field. The game status is updated accordingly.
            If the board fills without a winner, the status is set to DRAW.
            If neither applies, the current player is switched for the next move.
        """
        # 1) Check if game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move in a completed game")

        # 2) Validate coordinates are within board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Coordinates are outside the board")

        # 3) Validate the cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Cell is already occupied")

        # Perform the move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for a win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Update game status and winner
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not switch player since the game has ended
            return

        # If no win, check for a draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # If no win or draw, switch player
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """
        Reset the game to its initial state.

        This method clears the board, resets the history, resets the game status
        to IN_PROGRESS, clears any winner information, and restores the starting
        player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Player | None]]:
        """
        Get a snapshot of the current board state.

        Returns:
            A deep copy of the board's grid as a 2D list.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Get the player whose turn it currently is.

        Returns:
            The Player object representing the current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """
        Get the current status of the game.

        Returns:
            The Status enum value indicating the current game state.
        """
        return self._status

    def winner(self) -> Player | None:
        """
        Get the player who won the game, if any.

        Returns:
            The Player object who won, or None if the game is still in progress
            or ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """
        Get the history of moves made in the current game.

        Returns:
            A shallow copy of the internal move history list.
        """
        return self._history.copy()