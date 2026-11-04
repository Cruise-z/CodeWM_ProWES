"""
Game state update module for the tank battle game.

This module implements the game state management logic,
including tracking game status and updating game conditions.
"""

from typing import List, Tuple


class State:
    """
    Game state class for managing the overall game conditions and status.
    
    This class handles the tracking of game state including whether the game
    is running, scoring, and other game-related information.
    """

    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._running = True
        self._score = 0
        self._tank_health = 100
        self._projectiles_fired = 0

    def update(self) -> None:
        """
        Update the game state based on current conditions.
        
        This method performs necessary state updates such as:
        - Checking if the game should continue running
        - Updating scores
        - Managing health states
        """
        # In a more complex implementation, this might check for win/lose conditions
        # For now, we'll just ensure the game continues unless explicitly stopped
        pass

    def is_running(self) -> bool:
        """
        Check if the game is currently running.
        
        Returns:
            True if the game is running, False otherwise
        """
        return self._running

    def set_running(self, running: bool) -> None:
        """
        Set the running state of the game.
        
        Args:
            running: Boolean indicating if the game should be running
        """
        self._running = running

    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score value
        """
        return self._score

    def add_score(self, points: int) -> None:
        """
        Add points to the current game score.
        
        Args:
            points: Number of points to add
        """
        self._score += points

    def get_tank_health(self) -> int:
        """
        Get the current tank health.
        
        Returns:
            Current tank health value
        """
        return self._tank_health

    def reduce_tank_health(self, damage: int) -> None:
        """
        Reduce tank health by specified damage amount.
        
        Args:
            damage: Amount of damage to apply to tank health
        """
        self._tank_health -= damage
        if self._tank_health < 0:
            self._tank_health = 0

    def get_projectiles_fired(self) -> int:
        """
        Get the total number of projectiles fired.
        
        Returns:
            Total count of projectiles fired
        """
        return self._projectiles_fired

    def increment_projectiles_fired(self) -> None:
        """
        Increment the projectile counter.
        """
        self._projectiles_fired += 1