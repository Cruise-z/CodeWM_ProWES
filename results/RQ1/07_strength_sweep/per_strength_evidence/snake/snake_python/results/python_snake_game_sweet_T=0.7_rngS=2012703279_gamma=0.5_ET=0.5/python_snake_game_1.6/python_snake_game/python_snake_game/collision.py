"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake and food, as well as snake collisions with itself.
"""

from typing import Tuple
from .snake import Snake
from .food import Food


class Collision:
    """Handles collision detection in the game."""
    
    @staticmethod
    def check_collision(snake: Snake, food: Food, grid_width: int, grid_height: int) -> dict:
        """
        Check for collisions between the snake and food, and between the snake and itself.
        
        Args:
            snake: The Snake instance to check collisions for.
            food: The Food instance to check collisions against.
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            
        Returns:
            Dictionary containing collision information:
            {
                "snake_food_collision": bool,
                "snake_self_collision": bool,
                "boundary_collision": bool
            }
        """
        # Check if snake head collides with food
        snake_food_collision = snake.head == food.position
        
        # Check if snake collides with itself
        snake_self_collision = snake.head in snake.segments[1:]
        
        # Check if snake hits the boundary
        head_x, head_y = snake.head
        boundary_collision = (
            head_x < 0 or 
            head_x >= grid_width or 
            head_y < 0 or 
            head_y >= grid_height
        )
        
        return {
            "snake_food_collision": snake_food_collision,
            "snake_self_collision": snake_self_collision,
            "boundary_collision": boundary_collision
        }
    
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake: The Snake instance.
            food: The Food instance.
            
        Returns:
            True if snake head collides with food, False otherwise.
        """
        return snake.head == food.position
    
    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake collides with itself.
        
        Args:
            snake: The Snake instance.
            
        Returns:
            True if snake collides with itself, False otherwise.
        """
        return snake.head in snake.segments[1:]
    
    @staticmethod
    def check_boundary_collision(snake: Snake, grid_width: int, grid_height: int) -> bool:
        """
        Check if the snake hits the boundary of the game grid.
        
        Args:
            snake: The Snake instance.
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            
        Returns:
            True if snake hits the boundary, False otherwise.
        """
        head_x, head_y = snake.head
        return (
            head_x < 0 or 
            head_x >= grid_width or 
            head_y < 0 or 
            head_y >= grid_height
        )