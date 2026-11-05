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
            InvalidMoveError: If the move is invalid (out-of-bounds or occupied cell).
        """
        # Step 1: Check if game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Validate board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Step 4: Make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Step 5: Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle player since game has ended
            return

        # Step 6: Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            # Do NOT toggle player since game has ended
            return

        # Step 7: Toggle player for next turn
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears the board, resets history, winner, and current player.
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
            The Player (X or O) whose turn it is.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The Status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner of the game if it has been won.

        Returns:
            The winning Player (X or O) if the game has ended in a win;
            None otherwise.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a shallow copy of the move history.

        Returns:
            A list containing all the Moves played in the game so far.
        """
        return self._history.copy()