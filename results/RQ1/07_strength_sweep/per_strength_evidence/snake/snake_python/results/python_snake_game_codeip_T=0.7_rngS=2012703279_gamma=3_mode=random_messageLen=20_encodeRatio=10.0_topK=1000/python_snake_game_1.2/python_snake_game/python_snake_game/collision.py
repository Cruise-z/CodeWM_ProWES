"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision
detection between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """Handles collision detection in the game."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize collision detector with grid dimensions.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
    
    def check_collision(self, snake: Snake, food: Food) -> str:
        """
        Check for collisions in the game.
        
        Args:
            snake: The snake object.
            food: The food object.
            
        Returns:
            String indicating collision type:
            - "none": No collision
            - "wall": Snake hit wall
            - "self": Snake collided with itself
            - "food": Snake ate food
        """
        # Check if snake hit the wall
        head_pos = snake.get_head_position()
        if (head_pos[0] < 0 or head_pos[0] >= self._grid_width or 
            head_pos[1] < 0 or head_pos[1] >= self._grid_height):
            return "wall"
        
        # Check if snake collided with itself
        if snake.check_collision_with_self():
            return "self"
        
        # Check if snake ate food
        if head_pos == food.get_position():
            return "food"
        
        return "none"