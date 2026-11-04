"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake and various game elements.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """Handles collision detection in the game."""
    
    @staticmethod
    def check_collision(snake: Snake, food: Food, grid_width: int, grid_height: int) -> dict:
        """
        Check for collisions in the game.
        
        Args:
            snake: The Snake instance to check collisions for.
            food: The Food instance to check collisions with.
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            
        Returns:
            Dictionary containing collision status and type.
        """
        # Check if snake hit the wall
        head_x, head_y = snake.head
        if (head_x < 0 or head_x >= grid_width or 
            head_y < 0 or head_y >= grid_height):
            return {"collided": True, "type": "wall"}
        
        # Check if snake hit itself
        if snake.head in snake.segments[1:]:
            return {"collided": True, "type": "self"}
        
        # Check if snake ate food
        if snake.head == food.position:
            return {"collided": True, "type": "food"}
        
        # No collision
        return {"collided": False, "type": "none"}
    
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head collides with food.
        
        Args:
            snake: The Snake instance.
            food: The Food instance.
            
        Returns:
            True if snake head and food position match, False otherwise.
        """
        return snake.head == food.position
    
    @staticmethod
    def check_wall_collision(snake: Snake, grid_width: int, grid_height: int) -> bool:
        """
        Check if the snake's head hits the wall.
        
        Args:
            snake: The Snake instance.
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            
        Returns:
            True if snake head hits wall, False otherwise.
        """
        head_x, head_y = snake.head
        return (head_x < 0 or head_x >= grid_width or 
                head_y < 0 or head_y >= grid_height)
    
    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake's head collides with its own body.
        
        Args:
            snake: The Snake instance.
            
        Returns:
            True if snake head hits itself, False otherwise.
        """
        return snake.head in snake.segments[1:]