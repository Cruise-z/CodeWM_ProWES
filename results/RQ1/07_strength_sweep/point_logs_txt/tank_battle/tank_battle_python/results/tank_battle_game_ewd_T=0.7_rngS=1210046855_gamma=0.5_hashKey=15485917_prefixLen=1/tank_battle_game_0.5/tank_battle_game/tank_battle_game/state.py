"""
Game state management module for the tank battle game.

This module implements the game state update logic, handling the progression
of game information such as scores, health, and game status.
"""

from typing import Dict, Any


class State:
    """
    Manages the overall game state and updates it accordingly.
    
    This class encapsulates the game's state information and provides
    methods to update and retrieve game state data.
    """

    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial game state including score, health, and game status.
        """
        self._game_data: Dict[str, Any] = {
            "score": 0,
            "tank_health": 100,
            "projectiles_fired": 0,
            "game_over": False,
            "winner": None
        }

    def update(self) -> None:
        """
        Update the game state based on current game conditions.
        
        This method would typically be called at the end of each game cycle
        to update scores, health, and other game statistics.
        """
        # In a more complex implementation, this would contain logic
        # to update game state based on events like hits, misses, etc.
        # For now, we'll just ensure the state is properly maintained
        
        # Example update logic (can be extended):
        # - Increase score for successful hits
        # - Decrease tank health when hit
        # - Check win/lose conditions
        pass

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            A dictionary containing all current game state information.
        """
        return self._game_data.copy()

    def set_score(self, score: int) -> None:
        """
        Set the current game score.
        
        Args:
            score: The new score value to set.
        """
        self._game_data["score"] = score

    def increment_score(self, points: int) -> None:
        """
        Increment the current game score by specified points.
        
        Args:
            points: The number of points to add to the score.
        """
        self._game_data["score"] += points

    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score value.
        """
        return self._game_data["score"]

    def set_tank_health(self, health: int) -> None:
        """
        Set the tank's health points.
        
        Args:
            health: The new health value to set.
        """
        self._game_data["tank_health"] = health

    def decrement_tank_health(self, damage: int) -> None:
        """
        Decrease the tank's health by specified damage amount.
        
        Args:
            damage: The amount of damage to apply to tank health.
        """
        self._game_data["tank_health"] = max(0, self._game_data["tank_health"] - damage)

    def get_tank_health(self) -> int:
        """
        Get the current tank health.
        
        Returns:
            The current tank health value.
        """
        return self._game_data["tank_health"]

    def set_projectiles_fired(self, count: int) -> None:
        """
        Set the total number of projectiles fired.
        
        Args:
            count: The new projectile count to set.
        """
        self._game_data["projectiles_fired"] = count

    def increment_projectiles_fired(self) -> None:
        """
        Increment the projectile counter by one.
        """
        self._game_data["projectiles_fired"] += 1

    def get_projectiles_fired(self) -> int:
        """
        Get the total number of projectiles fired.
        
        Returns:
            The current projectile count.
        """
        return self._game_data["projectiles_fired"]

    def set_game_over(self, over: bool) -> None:
        """
        Set the game over status.
        
        Args:
            over: True if the game should be marked as over, False otherwise.
        """
        self._game_data["game_over"] = over

    def is_game_over(self) -> bool:
        """
        Check if the game is currently over.
        
        Returns:
            True if the game is over, False otherwise.
        """
        return self._game_data["game_over"]

    def set_winner(self, winner: str) -> None:
        """
        Set the winner of the game.
        
        Args:
            winner: The name or identifier of the winning player/team.
        """
        self._game_data["winner"] = winner

    def get_winner(self) -> str:
        """
        Get the winner of the game.
        
        Returns:
            The name or identifier of the winning player/team, or None if no winner.
        """
        return self._game_data["winner"]