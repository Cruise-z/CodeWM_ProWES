"""
Orchestration engine for the Caro game.

This module contains the CaroGame class which coordinates the gameplay,
including move validation, game state updates, win detection, and turn
management.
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
    Orchestration engine for a Caro game.
    
    This class manages the game state, including the board, player turns,
    game status, and move history. It enforces game rules and validates
    moves according to the specified precedence.
    
    Attributes:
        _board (Board): The game board representing the current game state.
        _current_player (Player): The player whose turn it currently is.
        _first_player (Player): The player who starts the game.
        _status (Status): Current game status (IN_PROGRESS, X_WON, O_WON, DRAW).
        _winner (Player | None): Winner if game has ended in a win, otherwise None.
        _history (list[Move]): List of all moves made in the current game.
    """
    
    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a new CaroGame instance.
        
        Args:
            size (int): The size of the square board (default 15). Must be >= 1.
            first_player (Player): The player to go first (default Player.X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: List[Move] = []
    
    def move(self, row: int, col: int) -> None:
        """
        Execute a move for the current player at the specified position.
        
        This method implements the core game mechanics:
        1) Validates that the game is still in progress
        2) Checks if position is within board bounds
        3) Checks if position is empty
        4) Places the player's stone
        5) Checks for a winning condition
        6) Handles game end scenarios (win or draw)
        7) Toggles player turn if game continues
        
        Args:
            row (int): Row index of the move (zero-based).
            col (int): Column index of the move (zero-based).
            
        Raises:
            GameOverError: If move is attempted after game has ended.
            InvalidMoveError: If move is outside of board bounds or on an
                              occupied cell.
        """
        # Step 1: Game over validation - if not IN_PROGRESS, raise GameOverError
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Game is already over.")
        
        # Step 2: Boundary check
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Position is out of board bounds.")
        
        # Step 3: Occupancy check
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Position is already occupied.")
        
        # Step 4: Make move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)
        
        # Step 5: Check for winner
        if has_five_or_more(self._board, row, col, self._current_player):
            # Set status and winner, then do NOT toggle current player
            if self._current_player == Player.X:
                self._status = Status.X_WON
                self._winner = Player.X
            else:
                self._status = Status.O_WON
                self._winner = Player.O
            return
        
        # Step 6: Draw condition check
        if self._board.is_full():
            self._status = Status.DRAW
            return
        
        # Step 7: Toggle player for next turn
        self._current_player = Player.O if self._current_player == Player.X else Player.X
    
    def reset(self) -> None:
        """
        Reset the game to initial state.
        
        This method clears the board, resets the history, clears any winner,
        and restores the starting player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()
    
    def board(self) -> List[List[Player | None]]:
        """
        Return a snapshot of the current board state.
        
        Returns:
            list[list[Player | None]]: Copy of the board's grid.
        """
        return self._board.to_matrix()
    
    def current_player(self) -> Player:
        """
        Return the player whose turn it currently is.
        
        Returns:
            Player: The current active player.
        """
        return self._current_player
    
    def status(self) -> Status:
        """
        Return the current game status.
        
        Returns:
            Status: The game status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status
    
    def winner(self) -> Player | None:
        """
        Return the winner if the game has ended in a win.
        
        Returns:
            Player | None: The winning player if game ended in a win,
                          None otherwise.
        """
        return self._winner
    
    def history(self) -> List[Move]:
        """
        Return a list of all moves made in the current game.
        
        Note: The returned list is a shallow copy to prevent external
              modification.
              
        Returns:
            list[Move]: The move history for current game.
        """
        return self._history.copy()