"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .types import Player, Status


class CaroGame:
    """Main game engine for Caro.

    This class orchestrates game state transitions, move validation,
    win/draw detection, and history management.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The size of the square board (default is 15).
            first_player: The player who starts the game (default is Player.X).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move by the current player at the specified position.

        Validation follows strict precedence:
        1. Check if game is already over (GameOverError)
        2. Check if move is within board boundaries (InvalidMoveError)
        3. Check if cell is empty (InvalidMoveError)
        4. If valid, place the stone and update game state
        5. Check for win condition or draw
        6. Toggle player if game continues

        Args:
            row: The row index where the stone is to be placed.
            col: The column index where the stone is to be placed.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is invalid (out of bounds or occupied cell).
        """
        # 1. Check if game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move in a finished game.")

        # 2. Check if move is within board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Move is outside the board boundaries.")

        # 3. Check if cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Cannot place a stone on an occupied cell.")

        # 4. Valid move: place the stone
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # 5. Check for win or draw
        if self._check_win(row, col):
            # Win condition met
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            # Draw condition met
            self._status = Status.DRAW
        else:
            # Continue playing
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def _check_win(self, row: int, col: int) -> bool:
        """Check if the last move resulted in a win for the current player.

        Args:
            row: The row of the last placed stone.
            col: The column of the last placed stone.

        Returns:
            True if the current player has won, False otherwise.
        """
        from .rules import has_five_or_more
        return has_five_or_more(
            self._board, 
            row, 
            col, 
            self._current_player
        )

    def reset(self) -> None:
        """Reset the game to its initial state.

        Clears the board, resets history, winner, and current player
        to the first player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the current board's grid representation.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The current player (Player.X or Player.O).
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current game status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player, if any.

        Returns:
            The winning player (Player.X or Player.O) if the game was won;
            None if the game is still in progress or ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of moves made in the current game.

        Returns:
            A shallow copy of the move history.
        """
        return self._history[:]