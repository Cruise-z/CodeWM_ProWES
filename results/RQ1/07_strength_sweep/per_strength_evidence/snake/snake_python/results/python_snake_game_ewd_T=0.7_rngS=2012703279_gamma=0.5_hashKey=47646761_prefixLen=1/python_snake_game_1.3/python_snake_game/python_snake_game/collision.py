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
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    including snake-food, snake-boundary, and snake-self collisions.
    """
    
    def __init__(self, screen_width: int, screen_height: int, grid_size: int = 10):
        """
        Initialize the collision detector with game dimensions.
        
        Args:
            screen_width: Width of the game screen in pixels.
            screen_height: Height of the game screen in pixels.
            grid_size: Size of the grid cells in pixels.
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._grid_size = grid_size
        
    def check_snake_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake object to check.
            food: The Food object to check against.
            
        Returns:
            True if the snake's head is at the same position as the food,
            False otherwise.
        """
        snake_head = snake.get_position()
        food_position = food.get_position()
        return snake_head == food_position
        
    def check_snake_boundary_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake object to check.
            
        Returns:
            True if the snake's head is outside the game boundaries,
            False otherwise.
        """
        head_x, head_y = snake.get_position()
        
        # Check if head is outside the screen boundaries
        if (head_x < 0 or head_x >= self._screen_width or 
            head_y < 0 or head_y >= self._screen_height):
            return True
            
        return False
        
    def check_snake_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check.
            
        Returns:
            True if the snake's head has collided with any of its body segments,
            False otherwise.
        """
        return snake.check_self_collision()