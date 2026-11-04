"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game loop and manages game state."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the game with default grid dimensions.
        
        Args:
            grid_width: Width of the game grid (default: 20).
            grid_height: Height of the game grid (default: 15).
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        self._game_over = False
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # In a real implementation, this would contain the main game loop
        # with pygame event handling, rendering, etc.
        # For now, we'll simulate a basic game flow
        
        # Check initial collision
        collision_result = self._collision.check_collision(self._snake, self._food)
        
        # Simulate game progression
        self._snake.move()
        
        # Check for collisions after movement
        collision_result = self._collision.check_collision(self._snake, self._food)
        
        # Handle food consumption
        if collision_result == "food":
            self._snake.grow()
            self._food.generate_food()
            
        # Check for game over conditions
        if collision_result in ["wall", "self"]:
            self._game_over = True
            
        return "success" if not self._game_over else "game_over"
        
    def get_game_state(self) -> dict:
        """
        Get the current state of the game.
        
        Returns:
            dict: Dictionary containing game state information.
        """
        return {
            "snake_segments": self._snake.segments,
            "food_position": self._food.position,
            "game_over": self._game_over
        }
        
    def change_snake_direction(self, direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            direction: Tuple (dx, dy) representing the new direction.
        """
        self._snake.change_direction(direction)