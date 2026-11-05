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
    def check_collision(snake: Snake, food: Food, grid_width: int, grid_height: int) -> dict:
        """
        Check for collisions in the game.
        
        Args:
            snake: The Snake object to check collisions for.
            food: The Food object to check collisions with.
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            
        Returns:
            Dictionary containing collision status and type.
        """
        # Get snake head position
        head = snake.get_head()
        
        # Check if snake hits the wall
        if (head[0] < 0 or head[0] >= grid_width or 
            head[1] < 0 or head[1] >= grid_height):
            return {"collided": True, "type": "wall"}
        
        # Check if snake collides with itself
        body = snake.get_body()
        if head in body[1:]:  # Head collides with any body segment except itself
            return {"collided": True, "type": "self"}
        
        # Check if snake eats food
        if head == food.get_position():
            return {"collided": True, "type": "food"}
        
        # No collision
        return {"collided": False, "type": "none"}
    
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake: The Snake object.
            food: The Food object.
            
        Returns:
            Boolean indicating if collision occurred.
        """
        return snake.get_head() == food.get_position()
    
    @staticmethod
    def check_wall_collision(snake: Snake, grid_width: int, grid_height: int) -> bool:
        """
        Check if the snake collides with the walls of the grid.
        
        Args:
            snake: The Snake object.
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            
        Returns:
            Boolean indicating if collision occurred.
        """
        head = snake.get_head()
        return (head[0] < 0 or head[0] >= grid_width or 
                head[1] < 0 or head[1] >= grid_height)
    
    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake collides with itself.
        
        Args:
            snake: The Snake object.
            
        Returns:
            Boolean indicating if collision occurred.
        """
        body = snake.get_body()
        head = snake.get_head()
        return head in body[1:]