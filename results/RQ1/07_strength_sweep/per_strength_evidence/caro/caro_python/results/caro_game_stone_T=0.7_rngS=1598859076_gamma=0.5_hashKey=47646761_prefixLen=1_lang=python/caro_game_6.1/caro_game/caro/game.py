"""
Orchestrator for the Caro game implementation.

This module contains the CaroGame class which orchestrates the gameplay
by managing game state, player turns, move validation, win detection,
and game reset functionality.
"""

from typing import List, TYPE_CHECKING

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
    """
    Represents a Caro game instance.
    
    This class manages the overall game state, including the board,
    current player, game status, and move history. It handles game logic
    such as validating moves, detecting wins, and switching between players.
    """
    
    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a CaroGame instance.
        
        Args:
            size: The size of the square game board (defaults to 15 for standard game).
            first_player: The player to start the game (defaults to Player.X).
            
        Raises:
            ValueError: If board size is less than 1.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: List[Move] = []
        
    def move(self, row: int, col: int) -> None:
        """
        Make a move at the specified position.
        
        This method performs the following validations in order:
        1. Check if the game is still in progress; if not, raise GameOverError
        2. Check if the target position is within board bounds; if not, raise InvalidMoveError
        3. Check if the target cell is empty; if not, raise InvalidMoveError
        
        If all validations pass:
        - Places the current player's stone on the board
        - Updates the game history with the new move
        - Checks for a winning condition
        - Updates game status accordingly (WIN or DRAW)
        - Switches to the next player if the game continues
        
        Args:
            row: The zero-based row index of the cell where the move is placed.
            col: The zero-based column index of the cell where the move is placed.
            
        Raises:
            GameOverError: If attempt is made to play after game has ended.
            InvalidMoveError: If move is out of bounds or targets an already occupied cell.
        """
        # Step 1: Validate game is in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move when the game is over.")
            
        # Step 2: Validate board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Position is out of board bounds.")
            
        # Step 3: Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Cell is already occupied.")
            
        # Perform the move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)
        
        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Set the winner and game status
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not switch player since the game is now over
            return
            
        # If no win, check for a draw
        if self._board.is_full():
            self._status = Status.DRAW
            return
            
        # If no win or draw, switch player
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """
        Reset the game to initial state.
        
        This method clears the board, resets the history, resets the status
        to IN_PROGRESS, clears any winner, and restores the starting player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List['Player | None']]:
        """
        Get a snapshot of the current board state.
        
        Returns:
            A deep copy of the board's grid as a 2D list.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Get the current active player.
        
        Returns:
            The player whose turn it currently is.
        """
        return self._current_player

    def status(self) -> Status:
        """
        Get the current game status.
        
        Returns:
            The current status of the game (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Player | None:
        """
        Get the winner of the game if available.
        
        Returns:
            The winning player if the game has been won, None otherwise.
        """
        return self._winner

    def history(self) -> List[Move]:
        """
        Get the history of moves made in the current game.
        
        Returns:
            A shallow copy of the history list.
        """
        return self._history[:]  # Return a shallow copy