"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles various collision
checks between game entities.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """Handles collision detection between game entities."""
    
    @staticmethod
    def check_collision(snake: Snake, food: Food, 
                       screen_width: int, screen_height: int) -> bool:
        """
        Check if the snake has collided with the food or boundaries.
        
        Args:
            snake: The Snake object to check collisions for
            food: The Food object to check against
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            
        Returns:
            True if collision occurred, False otherwise
        """
        # Check if snake ate the food
        if snake.get_head_position() == food.get_position():
            return True
            
        # Check if snake hit the boundary
        head_x, head_y = snake.get_head_position()
        if (head_x < 0 or head_x >= screen_width or 
            head_y < 0 or head_y >= screen_height):
            return True
            
        # Check if snake hit itself
        if snake.check_collision_with_self():
            return True
            
        return False
        
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake object to check
            food: The Food object to check against
            
        Returns:
            True if snake head and food position match, False otherwise
        """
        return snake.get_head_position() == food.get_position()
        
    @staticmethod
    def check_boundary_collision(snake: Snake, 
                                screen_width: int, screen_height: int) -> bool:
        """
        Check if the snake has hit the screen boundaries.
        
        Args:
            snake: The Snake object to check
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            
        Returns:
            True if collision with boundary occurred, False otherwise
        """
        head_x, head_y = snake.get_head_position()
        return (head_x < 0 or head_x >= screen_width or 
                head_y < 0 or head_y >= screen_height)
                
    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check
            
        Returns:
            True if collision with self occurred, False otherwise
        """
        return snake.check_collision_with_self()