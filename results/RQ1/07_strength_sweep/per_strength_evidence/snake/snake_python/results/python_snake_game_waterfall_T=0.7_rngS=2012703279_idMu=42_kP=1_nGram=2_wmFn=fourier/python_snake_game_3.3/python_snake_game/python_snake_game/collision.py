"""
Collision detection implementation for the Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check various types of collisions
    such as snake-food collision and snake-boundary collision.
    """
    
    @staticmethod
    def check_snake_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake object to check collision for
            food: The Food object to check collision with
            
        Returns:
            True if collision detected, False otherwise
        """
        snake_head = snake.get_head_position()
        food_position = food.get_position()
        
        return snake_head == food_position
    
    @staticmethod
    def check_snake_boundary_collision(snake: Snake, 
                                     screen_width: int, 
                                     screen_height: int,
                                     segment_size: int = 20) -> bool:
        """
        Check if the snake's head has collided with the game boundaries.
        
        Args:
            snake: The Snake object to check collision for
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            segment_size: The width and height of each snake segment
            
        Returns:
            True if collision detected, False otherwise
        """
        head_x, head_y = snake.get_head_position()
        
        # Check if head is outside the screen boundaries
        if (head_x < 0 or head_x >= screen_width or 
            head_y < 0 or head_y >= screen_height):
            return True
            
        return False
    
    @staticmethod
    def check_snake_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check collision for
            
        Returns:
            True if collision detected, False otherwise
        """
        return snake.is_colliding_with_self()