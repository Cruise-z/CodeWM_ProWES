"""Orchestration engine for the Caro game."""

from typing import List, Optional, cast
from .board import Board
from .move import Move
from .types import Player, Status
from .rules import has_five_or_more
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """Orchestrates moves, validates input, handles game state transitions."""

    def __init__(
        self,
        size: int = 15,
        first_player: Player = Player.X
    ) -> None:
        """Initialize the CaroGame with a specified board size and first player.

        Args:
            size: The size of the square board. Defaults to 15.
            first_player: The first player to move. Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move for the current player.

        Validates the move against all rules and applies it if valid.
        Updates the game state accordingly (win/draw/toggle).
        
        Raises:
            GameOverError: When trying to move while game is not IN_PROGRESS.
            InvalidMoveError: When the move is out-of-bounds or on occupied cell.
        """
        # 1. Check if game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2. Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3. Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed, proceed with move
        # 4. Update the board
        self._board.set_cell(row, col, self._current_player.value)

        # 5. Record the move
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # 6. Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Winner detected, set status and winner
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        else:
            # Not a win, check for draw
            if self._board.is_full():
                self._status = Status.DRAW
                self._winner = None
            else:
                # Continue playing, toggle to opponent
                self._current_player = (
                    Player.O if self._current_player == Player.X else Player.X
                )

    def reset(self) -> None:
        """Reset the game state to initial conditions.

        Board is cleared, history is cleared, game state is set to
        IN_PROGRESS, winner is cleared, and current player is set to first_player.
        """
        # Re-initialize board
        self._board = Board(self._board.size)
        # Clear history
        self._history = []
        # Reset game state
        self._status = Status.IN_PROGRESS
        # Clear winner
        self._winner = None
        # Restore starting player
        self._current_player = self._first_player

    def board(self) -> List[List[Optional[Player]]]:
        """Provide a snapshot of the current board.

        Returns:
            A matrix representing the current state of the board.
        """
        # The board's to_matrix returns the correct type, but we need a cast to match
        # what our type hints indicate (list[List[Optional[Player]]])
        return cast(List[List[Optional[Player]]], self._board.to_matrix())

    def current_player(self) -> Player:
        """Retrieve which player's turn it currently is.

        Returns:
            Player.X if it's player X's turn, Player.O if player O's turn.
        """
        return self._current_player

    def status(self) -> Status:
        """Retrieve current game state.

        Returns:
            Status.IN_PROGRESS if game continues, otherwise X_WON, O_WON, or DRAW.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieve winner if game was won.

        Returns:
            Player who won (X or O) if game was won, otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve history of all legal moves played in this session.

        Returns:
            A new list with copies (shallow) of all move records.
        """
        return self._history.copy()  # Defensive copy