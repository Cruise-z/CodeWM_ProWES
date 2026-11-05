"""
Game state management module for the tank battle game.

This module implements the game state updates and management logic.
"""

from typing import Optional, Tuple


class State:
    """
    Game state class for managing the overall game state and status.
    
    This class handles game initialization, tracking game status, and determining
    when the game should end.
    """

    def __init__(self, max_rounds: int = 1000) -> None:
        """
        Initialize the game state.
        
        Args:
            max_rounds: Maximum number of rounds before game ends
        """
        self._max_rounds = max_rounds
        self._current_round = 0
        self._game_over = False
        self._game_status = "playing"
        self._winner = None

    def initialize(self) -> None:
        """
        Initialize the game state at the beginning of a new game.
        
        Resets all game state variables to their initial values.
        """
        self._current_round = 0
        self._game_over = False
        self._game_status = "playing"
        self._winner = None

    def update(self, collision_result: Optional[Tuple[float, float]]) -> None:
        """
        Update the game state based on game events.
        
        Args:
            collision_result: Position tuple of collision point, or None if no collision
        """
        self._current_round += 1
        
        # Check if maximum rounds reached
        if self._current_round >= self._max_rounds:
            self._game_over = True
            self._game_status = "round_limit_reached"
            return
            
        # Check for collision (simplified win condition)
        if collision_result is not None:
            self._game_over = True
            self._game_status = "collision_detected"
            self._winner = "tank"

    def is_game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            Boolean indicating whether the game is over
        """
        return self._game_over

    def get_game_status(self) -> str:
        """
        Get the current game status.
        
        Returns:
            String describing the current game status
        """
        return self._game_status

    def get_winner(self) -> Optional[str]:
        """
        Get the winner of the game.
        
        Returns:
            String indicating the winner, or None if no winner yet
        """
        return self._winner