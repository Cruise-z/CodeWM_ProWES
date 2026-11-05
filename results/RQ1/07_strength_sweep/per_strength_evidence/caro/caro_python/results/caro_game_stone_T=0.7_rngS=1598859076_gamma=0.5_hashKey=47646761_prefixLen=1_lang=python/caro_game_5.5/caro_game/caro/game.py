"""
Orchestrator for the Caro (Gomoku) game implementation.

This module contains the CaroGame class which coordinates the gameplay,
managing the board state, player turns, win detection, and game reset logic.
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
    Represents a Caro (Gomoku) game instance.
    
    This class handles game orchestration including:
    - Managing board state
    - Tracking player turns
    - Enforcing game rules and validations
    - Detecting win conditions
    - Handling game resets
    """
    
    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a new CaroGame instance.
        
        Args:
            size (int): The size of the square game board. Defaults to 15.
            first_player (Player): The player to make the first move. Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: List[Move] = []
    
    def move(self, row: int, col: int) -> None:
        """
        Execute a player move at the specified coordinates.
        
        This method handles move validation in the following precedence:
        1. Check if the game is still in progress; if not, raise GameOverError
        2. Validate if the target position is within board bounds
        3. Validate if the target position is empty
        4. Place the player's stone on the board
        5. Check for a winning condition
           - If won: update status and set winner, then do NOT toggle current player
           - If not won: check for a draw
           - If not drawn: toggle current player
        
        Args:
            row (int): Row index of the target position.
            col (int): Column index of the target position.
            
        Raises:
            GameOverError: If attempt is made to play after game has ended.
            InvalidMoveError: If move is out of bounds or on an occupied cell.
        """
        # Step 1: Check if game is still in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move when the game is over.")
        
        # Step 2: Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Position is out of board bounds.")
        
        # Step 3: Validate if position is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Position is already occupied.")
        
        # Step 4: Make move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)
        
        # Step 5: Check for winner
        if has_five_or_more(self._board, row, col, self._current_player):
            # Update game status and set winner
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not toggle the player as the game has ended
        else:
            # Not won; now determine if draw or continue
            if self._board.is_full():
                # Board is full, game ends in a draw
                self._status = Status.DRAW
            else:
                # Game continues; toggle current player
                self._current_player = Player.O if self._current_player == Player.X else Player.X
    
    def reset(self) -> None:
        """
        Reset the game to initial state.
        
        This method clears the board, resets the history, resets the status,
        and restores the starting player.
        """
        # Reinitialize the board
        self._board = Board(self._board.size)
        # Clear history
        self._history = []
        # Reset state
        self._status = Status.IN_PROGRESS
        self._winner = None
        # Restore first player as current player
        self._current_player = self._first_player
    
    def board(self) -> List[List[Player | None]]:
        """
        Return a snapshot of the current board state.
        
        Returns:
            list[list[Player | None]]: A deep copy of the board matrix.
        """
        return self._board.to_matrix()
    
    def current_player(self) -> Player:
        """
        Return the player whose turn it currently is.
        
        Returns:
            Player: The player whose turn it currently is.
        """
        return self._current_player
    
    def status(self) -> Status:
        """
        Return the current game status.
        
        Returns:
            Status: The current game status (in progress, win, or draw).
        """
        return self._status
    
    def winner(self) -> Player | None:
        """
        Return the player who won the game, if any.
        
        Returns:
            Player | None: The winning player, or None if no winner yet.
        """
        return self._winner
    
    def history(self) -> List[Move]:
        """
        Return the history of moves.
        
        Returns:
            list[Move]: A shallow copy of the move history.
        """
        return self._history.copy()