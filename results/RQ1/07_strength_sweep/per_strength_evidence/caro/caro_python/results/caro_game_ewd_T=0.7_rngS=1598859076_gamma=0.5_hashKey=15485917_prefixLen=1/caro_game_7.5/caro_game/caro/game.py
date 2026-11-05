"""Orchestration engine for the Caro game.

This module implements the core CaroGame class responsible for managing game
state transitions, move validation, and win/draw detection. It orchestrates the
flow between the board representation, move history, and rule verification.
"""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for the Caro game.

    This class manages the overall state of a Caro game including the board
    state, current player, game status, and move history. It implements the
    game rules for validating moves, determining wins, and handling game resets.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initializes a new Caro game.

        Args:
            size: The dimension of the square board (size x size). Defaults to 15.
            first_player: The player who starts the game. Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Executes a move for the current player at the specified coordinates.

        The method follows strict validation precedence:
        1. First checks whether the game is over and raises GameOverError if needed.
        2. Then verifies that the coordinates are valid board locations.
        3. Then verifies that the cell at these coordinates is currently empty.

        On successful validation:
        - Places the current player's stone at (row, col)
        - Records the move in the history
        - Checks if this move resulted in a win condition using game rules.
        - If win condition is met: updates status, sets the winner, and stops turn progression
        - If no win: checks for draw (full board); else toggles player and keeps IN_PROGRESS
        - Raises appropriate exceptions for failed validations

        Args:
            row: The row coordinate where the stone is to be placed (integer).
            col: The column coordinate where the stone is to be placed (integer).
        
        Raises:
            GameOverError: If the current game status is not IN_PROGRESS (game already ended).
            InvalidMoveError: If the coordinates exceed board boundaries or the cell isn't empty.
        """
        # 1st Validation: If game status prevents moves, raise error immediately 
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()
        
        # 2nd & 3rd: Validate board bounds + occupied cell
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()
        
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Apply move if validated
        self._board.set_cell(row, col, self._current_player)
        
        # Record move for future reference/history
        current_move = Move(row, col, self._current_player)
        self._history.append(current_move) 

        # Check if this move caused victory 
        win_status: bool = has_five_or_more(self._board, row, col, self._current_player)
        
        if win_status:  
            if self._current_player == Player.X:
                self._status = Status.X_WON  
            else:  
                self._status = Status.O_WON  
            self._winner = self._current_player
        elif self._board.is_full():  
            self._status = Status.DRAW
        else:  
            # Toggle player for the next turn if neither won nor draw
            if self._current_player == Player.X:
                self._current_player = Player.O  
            else:  
                self._current_player = Player.X  

    def reset(self) -> None:
        """Resets the game to initial starting state.

        Resets the internal board to all-empty state.
        Resets the history, status, and current player settings back
        to their defaults as if a completely new game started.
        """
        self._board = Board() # Reinitializes default-size (_=15) board
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None 
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Returns an immutable copy of the current board layout.

        Provides read access to the current board's state as it would appear
        visually, allowing observers such as UIs or analysis functions to inspect,
        without modifying, the current board setup.
    
        Return:
            Deep copy of the underlying grid (list[list[player or null]])
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Returns the Player currently expected to make a move.

         This represents who has turn access to place the next stone in the current
         phase, assuming that game rules permit further play.
     
         Return:
             The current player (Player X OR Player O - either way indicating whose move 
             it technically currently is).
        """
        return self._current_player
    
    def status(self) -> Status:
        """Returns current global game status.

         This indicates whether the match has concluded (with a win or a drawn result),
         in progress, and who has won if anyone.

         Return:
             Game status (e.g. IN_PROGRESS, DRAW, etc.)
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Returns winning player, if any; otherwise None.
         
         If the current status equals X_WON or O_WON then this function should reveal
         which Player won (regardless if it was the X_PLAYER who moved last or the O_PLAYER).

         Return:
             Winning Party if Game has concluded in a win, otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Returns shallow copy of move history.
         
         This enables clients like automated tests and UIs to review what transpired
         during gameplay and potentially re-replicate or visualize past sequences.

         Return:
             List of all successful played Moves since start of game (or last reset),
              in temporal order.
        """
        return self._history[:]