"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, including collisions with food,
    boundaries, and the snake's own body.
    """

    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake instance to check collision for
            food: The Food instance to check collision against
            
        Returns:
            True if snake head collides with food, False otherwise
        """
        snake_head = snake.head
        food_position = food.get_position()
        
        return snake_head == food_position

    @staticmethod
    def check_boundary_collision(snake: Snake, screen_width: int, screen_height: int) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake instance to check collision for
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            
        Returns:
            True if snake head collides with boundary, False otherwise
        """
        head_x, head_y = snake.head
        segment_size = snake.get_segment_size()
        
        # Check if head is outside screen boundaries
        if (head_x < 0 or head_x >= screen_width or 
            head_y < 0 or head_y >= screen_height):
            return True
            
        return False

    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check collision for
            
        Returns:
            True if snake collides with itself, False otherwise
        """
        return snake.check_collision_with_self()