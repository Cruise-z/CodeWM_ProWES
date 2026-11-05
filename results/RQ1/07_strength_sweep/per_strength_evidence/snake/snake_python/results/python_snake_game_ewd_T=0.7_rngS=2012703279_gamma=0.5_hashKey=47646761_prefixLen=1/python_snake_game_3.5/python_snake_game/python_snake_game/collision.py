"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision
detection between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay.
    """
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize the collision detector with game grid dimensions.
        
        Args:
            grid_width: The width of the game grid
            grid_height: The height of the game grid
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
    
    def check_collision(self, snake: Snake, food: Food) -> str:
        """
        Check for collisions in the game.
        
        Args:
            snake: The snake object
            food: The food object
            
        Returns:
            A string indicating the type of collision or "no_collision"
        """
        # Check if snake collided with itself
        if snake.check_collision_with_self():
            return "self_collision"
        
        # Get snake head position
        head_position = snake.get_position()
        
        # Check if snake hit the boundary
        if (head_position[0] < 0 or head_position[0] >= self._grid_width or
            head_position[1] < 0 or head_position[1] >= self._grid_height):
            return "boundary_collision"
        
        # Check if snake ate the food
        if head_position == food.get_position():
            return "food_collision"
            
        return "no_collision"