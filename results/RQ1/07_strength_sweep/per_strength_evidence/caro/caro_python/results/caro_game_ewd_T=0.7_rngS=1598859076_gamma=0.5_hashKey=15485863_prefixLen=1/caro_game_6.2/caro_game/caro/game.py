"""Orchestration module for the Caro game logic."""

from typing import List
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Main game engine for Caro game.

    Manages game state, validates moves, and enforces game rules.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The width and height of the square board. Must be >= 1.
            first_player: The player who starts the game. Defaults to Player.X.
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
            row: The row coordinate where the move is made.
            col: The column coordinate where the move is made.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is out of bounds or on an occupied cell.
        """
        # Validate that game is still in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine winner and set status
            if self._current_player == Player.X:
                self._status = Status.X_WON
                self._winner = Player.X
            else:
                self._status = Status.O_WON
                self._winner = Player.O
        elif self._board.is_full():
            # Board is full, game ends in a draw
            self._status = Status.DRAW
        else:
            # Continue game with next player
            # Switch current player
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears the board, history, resets the status, winner, and
        sets the current player back to the first player.
        """
        # Reset the board to empty
        self._board = Board(self._board.size)
        # Clear game history
        self._history.clear()
        # Reset game status
        self._status = Status.IN_PROGRESS
        # Reset winner
        self._winner = None
        # Reset current player
        self._current_player = self._first_player

    def board(self) -> List[List[Player]]:
        """Return the current state of the board.

        Returns:
            A snapshot of the internal game board represented as a list of lists.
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
            The current state of the game (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Player:
        """Return the winning player if the game has ended.

        Returns:
            The player who won the game if it's won, otherwise returns None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Return the history of all moves made in the game.

        Returns:
            A list containing all moves made in the order played.
        """
        return self._history.copy()