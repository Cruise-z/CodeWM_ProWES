"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state
based on events and interactions during gameplay.
"""

from typing import Optional, Tuple


class State:
    """
    Game state management class for the tank battle game.
    
    This class handles the tracking and updating of game state information
    such as scores, game status, and win/lose conditions.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial state of the game including score tracking
        and game status indicators.
        """
        self._score: int = 0
        self._game_over: bool = False
        self._winner: Optional[str] = None
    
    def update(self, collision_result: Optional[Tuple[str, str]]) -> None:
        """
        Update the game state based on the latest collision event.
        
        This method processes collision information and updates the game state
        accordingly, potentially affecting score and game end conditions.
        
        Args:
            collision_result (Optional[Tuple[str, str]]): A tuple containing
                                                         the types of colliding entities,
                                                         or None if no collision occurred.
        """
        # Check if there was a collision
        if collision_result is not None:
            # For demonstration purposes, we'll increment score on collision
            # In a real implementation, this might depend on the type of collision
            self._score += 10
            
            # Example: if tank hits projectile, game could end
            # This is simplified logic - in practice, different collision types
            # might have different effects on game state
            if "tank" in collision_result and "projectile" in collision_result:
                self._game_over = True
                self._winner = "Tank"
    
    def is_game_over(self) -> bool:
        """
        Check if the game has reached its end conditions.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_over
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: The current score of the game.
        """
        return self._score
    
    def get_winner(self) -> Optional[str]:
        """
        Get the winner of the game, if any.
        
        Returns:
            Optional[str]: The name of the winner, or None if no winner yet.
        """
        return self._winner
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        This method clears the current game state and resets all values
        to their defaults, preparing for a new game session.
        """
        self._score = 0
        self._game_over = False
        self._winner = None