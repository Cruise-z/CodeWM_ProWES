"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake and various game elements.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """Handles collision detection logic for the Snake game."""
    
    @staticmethod
    def check_collision(snake: Snake, food: Food, grid_width: int, grid_height: int) -> bool:
        """
        Check if the snake has collided with the food, walls, or itself.
        
        Args:
            snake: The Snake instance to check collisions for.
            food: The Food instance to check against.
            grid_width: The width of the game grid.
            grid_height: The height of the game grid.
            
        Returns:
            True if a collision occurred, False otherwise.
        """
        # Get snake head position
        head_x, head_y = snake.get_head()
        
        # Check wall collision
        if (head_x < 0 or head_x >= grid_width or 
            head_y < 0 or head_y >= grid_height):
            return True
            
        # Check self collision (head collides with any body segment)
        body_segments = snake.get_body()
        # Skip the head when checking for self collision
        for segment in body_segments[1:]:
            if (head_x, head_y) == segment:
                return True
                
        # Check food collision
        if (head_x, head_y) == food.get_position():
            return True
            
        return False
        
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake instance to check collision for.
            food: The Food instance to check against.
            
        Returns:
            True if snake head collides with food, False otherwise.
        """
        return snake.get_head() == food.get_position()
        
    @staticmethod
    def check_wall_collision(snake: Snake, grid_width: int, grid_height: int) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake instance to check collision for.
            grid_width: The width of the game grid.
            grid_height: The height of the game grid.
            
        Returns:
            True if collision with wall occurred, False otherwise.
        """
        head_x, head_y = snake.get_head()
        return (head_x < 0 or head_x >= grid_width or 
                head_y < 0 or head_y >= grid_height)
                
    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check collision for.
            
        Returns:
            True if collision with self occurred, False otherwise.
        """
        head = snake.get_head()
        body_segments = snake.get_body()
        # Skip the head when checking for self collision
        for segment in body_segments[1:]:
            if head == segment:
                return True
        return False