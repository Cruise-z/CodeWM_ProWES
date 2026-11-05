"""Orchestration layer for the Caro game implementation."""

from typing import List, Optional

from caro.board import Board
from caro.errors import GameOverError, InvalidMoveError
from caro.move import Move
from caro.rules import has_five_or_more
from caro.types import Player, Status


class CaroGame:
    """Main game engine for Caro (Gomoku).

    This class orchestrates game state transitions, move validation,
    win/draw detection, and turn management according to Caro rules.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The dimension of the square board. Must be >= 1.
            first_player: The player to make the first move. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move for the current player at the specified position.

        Args:
            row: The row index where the move is attempted.
            col: The column index where the move is attempted.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is invalid due to bounds or
                              occupation.
        """
        # Step 1: Check if game has already ended
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Validate position is within board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Step 4: Make the move by updating board and history
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Step 5: Check for win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            # Set winner and status
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle player since game has ended
            return

        # Step 6: Check for draw condition
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Step 7: Toggle player and continue
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to initial state.

        This clears the board, resets history, winner, and status,
        and restores first player as the current player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the board's grid as a list of lists.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The Player (X or O) whose turn it currently is.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The Status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the player who won the game, if any.

        Returns:
            The winning Player (X or O) if the game was won;
            None if the game is in progress or ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a shallow copy of the move history.

        Returns:
            A list containing all Moves made in the game in order.
        """
        return self._history[:]