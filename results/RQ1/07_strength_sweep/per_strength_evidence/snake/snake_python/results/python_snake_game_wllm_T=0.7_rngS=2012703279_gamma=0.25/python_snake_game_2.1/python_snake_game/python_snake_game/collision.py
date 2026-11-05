"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the game.
    
    This class provides methods to check for collisions between the snake,
    food, and game boundaries.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize the collision detector with grid size.
        
        Args:
            grid_size: The dimensions of the game grid as (width, height)
        """
        self._grid_size = grid_size

    def check_collision(self, snake: Snake, food: Food) -> str:
        """
        Check for collisions in the game.
        
        Args:
            snake: The snake object to check collisions for
            food: The food object to check collisions with
            
        Returns:
            String indicating the type of collision:
            - "none" if no collision occurred
            - "food" if the snake ate the food
            - "wall" if the snake hit a wall
            - "self" if the snake collided with itself
        """
        # Check if snake hit the wall
        head_x, head_y = snake.head
        grid_width, grid_height = self._grid_size
        
        if (head_x < 0 or head_x >= grid_width or 
            head_y < 0 or head_y >= grid_height):
            return "wall"
            
        # Check if snake collided with itself
        if snake.collides_with_self():
            return "self"
            
        # Check if snake ate the food
        if snake.head == food.position:
            return "food"
            
        # No collision occurred
        return "none"