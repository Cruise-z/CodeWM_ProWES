"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision
detection between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as snake-self collisions,
    food consumption, and boundary violations.
    """
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize the collision detector with grid size.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
        """
        self._grid_size = grid_size
    
    def check_collision(self, snake: Snake, food: Food) -> str:
        """
        Check for all types of collisions and determine game state.
        
        Args:
            snake: The snake object to check collisions for
            food: The food object to check for consumption
            
        Returns:
            A string indicating the type of collision or no collision:
            - "self_collision" if snake collides with itself
            - "food_consumed" if snake head overlaps with food
            - "boundary_collision" if snake head goes out of bounds
            - "no_collision" if none of the above occurred
        """
        # Check if snake collides with itself
        if snake.check_collision_with_self():
            return "self_collision"
        
        # Check if snake head hits boundary
        head_x, head_y = snake.get_head()
        grid_width, grid_height = self._grid_size
        
        if (head_x < 0 or head_x >= grid_width or 
            head_y < 0 or head_y >= grid_height):
            return "boundary_collision"
        
        # Check if snake ate food
        if snake.get_head() == food.get_position():
            return "food_consumed"
        
        # No collision occurred
        return "no_collision"