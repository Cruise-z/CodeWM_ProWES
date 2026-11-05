"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the snake game.
    
    This class provides methods to check various types of collisions
    including snake-food collisions and snake-boundary collisions.
    """
    
    @staticmethod
    def check_snake_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake object to check collision for
            food: The Food object to check collision against
            
        Returns:
            True if snake head collides with food, False otherwise
        """
        snake_head = snake.get_head_position()
        food_position = food.get_position()
        
        return snake_head == food_position
    
    @staticmethod
    def check_snake_boundary_collision(snake: Snake, 
                                     grid_width: int, 
                                     grid_height: int,
                                     segment_size: int = 20) -> bool:
        """
        Check if the snake has collided with the game boundary.
        
        Args:
            snake: The Snake object to check collision for
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
            
        Returns:
            True if snake head collides with boundary, False otherwise
        """
        head_x, head_y = snake.get_head_position()
        
        # Check if head is outside the grid boundaries
        if (head_x < 0 or head_x >= grid_width * segment_size or
            head_y < 0 or head_y >= grid_height * segment_size):
            return True
            
        return False
    
    @staticmethod
    def check_snake_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check collision for
            
        Returns:
            True if snake collides with itself, False otherwise
        """
        return snake.check_collision_with_self()