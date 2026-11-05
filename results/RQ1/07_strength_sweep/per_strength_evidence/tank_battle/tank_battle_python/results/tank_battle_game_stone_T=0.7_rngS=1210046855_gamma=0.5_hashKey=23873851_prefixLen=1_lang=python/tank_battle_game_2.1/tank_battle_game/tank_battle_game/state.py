"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state
during the tank battle game lifecycle.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state including scores, health, and game status."""

    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial state of the game including scores, health,
        and game status flags.
        """
        self._game_over = False
        self._scores = {"player_1": 0, "player_2": 0}
        self._tank_health = {"player_1": 100, "player_2": 100}
        self._round_number = 1

    def update(self, 
               collision_detected: bool = False,
               player_hit: str = "",
               round_finished: bool = False) -> None:
        """
        Update the game state based on events during the game cycle.
        
        Args:
            collision_detected: Boolean indicating if a collision occurred.
            player_hit: String identifier of the player who was hit.
            round_finished: Boolean indicating if the current round has ended.
        """
        # Handle collision events
        if collision_detected and player_hit:
            # Reduce health of the hit player
            if player_hit in self._tank_health:
                self._tank_health[player_hit] -= 10
                # Check if player is destroyed
                if self._tank_health[player_hit] <= 0:
                    self._tank_health[player_hit] = 0
                    # End game if both players are destroyed
                    if all(health <= 0 for health in self._tank_health.values()):
                        self._game_over = True
        
        # Handle round finishing
        if round_finished:
            self._round_number += 1
            # Reset tank health for next round
            self._tank_health = {"player_1": 100, "player_2": 100}
        
        # Update scores based on events
        # For now, we'll just increment score for each collision
        # In a more complex game, this could be more nuanced
        if collision_detected:
            # Award points to the player whose projectile caused the collision
            # This is a simplified version - in reality, you'd track who fired what
            for player in self._scores:
                self._scores[player] += 1

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dictionary containing the current game state information.
        """
        return {
            "game_over": self._game_over,
            "scores": self._scores.copy(),
            "tank_health": self._tank_health.copy(),
            "round_number": self._round_number
        }

    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        This method can be used to restart the game or begin a new round.
        """
        self._game_over = False
        self._scores = {"player_1": 0, "player_2": 0}
        self._tank_health = {"player_1": 100, "player_2": 100}
        self._round_number = 1

    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            Boolean indicating whether the game has ended.
        """
        return self._game_over

    def get_round_number(self) -> int:
        """
        Get the current round number.
        
        Returns:
            Integer representing the current round.
        """
        return self._round_number