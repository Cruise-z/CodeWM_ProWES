"""
Game state management module for the tank battle game.

This module implements the game state update logic, handling the progression
of the game including score tracking, health status, and game over conditions.
"""

class State:
    """Manages the overall game state and updates it based on game events."""
    
    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._score = 0
        self._game_over = False
        self._tank_health = 100
        self._enemy_health = 100
    
    def update(self) -> None:
        """Update the game state based on recent events.
        
        This method handles state transitions such as scoring points,
        updating health status, and checking for game over conditions.
        """
        # Placeholder for state update logic
        # In a real implementation, this would:
        # - Update score based on hits
        # - Decrease health when hit
        # - Check win/lose conditions
        # - Update any UI elements or game statistics
        
        # For now, we'll just ensure the state remains consistent
        if self._tank_health <= 0:
            self._game_over = True
        elif self._enemy_health <= 0:
            self._game_over = True
    
    def get_score(self) -> int:
        """Get the current game score.
        
        Returns:
            int: The current score.
        """
        return self._score
    
    def get_game_over(self) -> bool:
        """Check if the game is over.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_over
    
    def get_tank_health(self) -> int:
        """Get the current tank health.
        
        Returns:
            int: The current tank health.
        """
        return self._tank_health
    
    def get_enemy_health(self) -> int:
        """Get the current enemy health.
        
        Returns:
            int: The current enemy health.
        """
        return self._enemy_health
    
    def set_score(self, score: int) -> None:
        """Set the game score.
        
        Args:
            score (int): The new score value.
        """
        self._score = score
    
    def set_game_over(self, game_over: bool) -> None:
        """Set the game over state.
        
        Args:
            game_over (bool): True to mark game as over, False otherwise.
        """
        self._game_over = game_over
    
    def set_tank_health(self, health: int) -> None:
        """Set the tank health.
        
        Args:
            health (int): The new tank health value.
        """
        self._tank_health = health
    
    def set_enemy_health(self, health: int) -> None:
        """Set the enemy health.
        
        Args:
            health (int): The new enemy health value.
        """
        self._enemy_health = health