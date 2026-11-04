"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake and various game elements.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """Handles collision detection in the game."""
    
    @staticmethod
    def check_collision(snake: Snake, food: Food, 
                       screen_width: int = 800, 
                       screen_height: int = 600) -> bool:
        """
        Check if the snake has collided with the food.
        
        Args:
            snake: The Snake object to check collision for
            food: The Food object to check collision against
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            
        Returns:
            True if the snake head collides with the food, False otherwise
        """
        # Check if snake head collides with food
        snake_head = snake.head
        food_position = food.position
        
        return snake_head == food_position
    
    @staticmethod
    def check_wall_collision(snake: Snake, 
                            screen_width: int = 800, 
                            screen_height: int = 600) -> bool:
        """
        Check if the snake has collided with the walls.
        
        Args:
            snake: The Snake object to check collision for
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            
        Returns:
            True if the snake head collides with any wall, False otherwise
        """
        head_x, head_y = snake.head
        
        # Check if head is outside the boundaries
        return (head_x < 0 or head_x >= screen_width or 
                head_y < 0 or head_y >= screen_height)
    
    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check collision for
            
        Returns:
            True if the snake head collides with any body segment, False otherwise
        """
        head = snake.head
        segments = snake.segments
        
        # Check if head collides with any body segment (excluding the head itself)
        for segment in segments[1:]:
            if head == segment:
                return True
                
        return False