"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state
based on events like collisions and game progress.
"""

from typing import Optional, Tuple


class State:
    """
    Game state manager class for the tank battle game.
    
    This class handles the tracking and updating of game state information
    including whether the game is over and other relevant game statistics.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial state of the game including game over status
        and other relevant tracking variables.
        """
        self._game_over: bool = False
        self._score: int = 0
    
    def update(self, collision_result: Optional[Tuple[bool, str]]) -> None:
        """
        Update the game state based on collision events.
        
        This method processes collision information and updates the game state
        accordingly, potentially affecting score, game over conditions, etc.
        
        Args:
            collision_result: Optional tuple containing collision information
                             where first element is boolean indicating if
                             collision occurred, second element is collision type string.
        """
        # Check if collision occurred and update state accordingly
        if collision_result is not None:
            collision_occurred, collision_type = collision_result
            
            if collision_occurred:
                # Increase score when collision occurs
                self._score += 10
                
                # Example: if tank hits projectile, game could end
                # This is simplified logic - in practice, this would depend
                # on the specific game rules and collision types
                if collision_type == "tank_projectile":
                    self._game_over = True
    
    def is_game_over(self) -> bool:
        """
        Check if the game has ended.
        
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