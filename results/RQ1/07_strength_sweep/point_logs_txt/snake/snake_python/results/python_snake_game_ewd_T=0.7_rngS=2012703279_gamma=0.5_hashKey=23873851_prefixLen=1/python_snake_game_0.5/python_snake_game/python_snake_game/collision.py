"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """Handles collision detection logic for the Snake game."""
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize the collision detector with game grid dimensions.
        
        Args:
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
    
    def check_collision(self, snake: Snake, food: Food) -> str:
        """
        Check for collisions between the snake and various game elements.
        
        Args:
            snake: The Snake object to check collisions for.
            food: The Food object to check collisions with.
            
        Returns:
            String indicating the type of collision:
            - "none": No collision occurred
            - "wall": Snake hit the wall
            - "self": Snake collided with itself
            - "food": Snake ate the food
        """
        # Get snake head position
        head_pos = snake.get_position()
        
        # Check wall collision
        head_x, head_y = head_pos
        if (head_x < 0 or head_x >= self._grid_width or 
            head_y < 0 or head_y >= self._grid_height):
            return "wall"
        
        # Check self collision
        if snake.collides_with_self():
            return "self"
        
        # Check food collision
        food_pos = food.get_position()
        if head_pos == food_pos:
            return "food"
        
        # No collision
        return "none"