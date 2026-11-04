"""
Collision detection module for the Snake Game.

This module implements the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
"""

from typing import Tuple
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check various types of collisions including:
    - Snake-food collision
    - Snake-wall collision
    - Snake-self collision
    """
    
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake object to check collision for
            food: The Food object to check collision against
            
        Returns:
            True if the snake's head is at the same position as the food,
            False otherwise
        """
        snake_head = snake.get_head_position()
        food_position = food.get_position()
        return snake_head == food_position
    
    @staticmethod
    def check_wall_collision(snake: Snake, screen_width: int, screen_height: int) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake object to check collision for
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            
        Returns:
            True if the snake's head is outside the game boundaries,
            False otherwise
        """
        head_x, head_y = snake.get_head_position()
        
        # Check if head is outside the screen boundaries
        if head_x < 0 or head_x >= screen_width or head_y < 0 or head_y >= screen_height:
            return True
        return False
    
    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check collision for
            
        Returns:
            True if the snake's head has collided with any of its body segments,
            False otherwise
        """
        return snake.check_self_collision()