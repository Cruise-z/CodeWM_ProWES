"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the snake game.
    
    This class provides methods to check various types of collisions
    such as snake-self collision, boundary collision, and food collision.
    """

    def __init__(self, grid_width: int = 50, grid_height: int = 50):
        """
        Initialize the collision detector with game grid dimensions.
        
        Args:
            grid_width: Width of the game grid in cells
            grid_height: Height of the game grid in cells
        """
        self._grid_width = grid_width
        self._grid_height = grid_height

    def check_collision(self, snake: Snake, food: Food) -> str:
        """
        Check for all types of collisions and return the collision type.
        
        Args:
            snake: The snake object to check collisions for
            food: The food object to check collisions with
            
        Returns:
            String indicating the type of collision:
            - "NONE" if no collision occurred
            - "SELF" if snake collides with itself
            - "BOUNDARY" if snake hits the boundary
            - "FOOD" if snake eats food
        """
        # Check if snake head hits boundary
        head_x, head_y = snake.head
        if (head_x < 0 or head_x >= self._grid_width or 
            head_y < 0 or head_y >= self._grid_height):
            return "BOUNDARY"
        
        # Check if snake collides with itself (excluding the head)
        body_segments = snake.get_body_segments()
        if snake.head in body_segments:
            return "SELF"
        
        # Check if snake eats food
        if not food.is_eaten and snake.head == food.position:
            return "FOOD"
        
        # No collision
        return "NONE"