"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake and various game elements.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """Handles collision detection for the snake game."""
    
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
            Dictionary containing collision information:
            {
                "head_collision": bool,  # True if snake head collides with body
                "food_collision": bool,  # True if snake head collides with food
                "wall_collision": bool   # True if snake head collides with wall
            }
        """
        # Get snake head position
        head = snake.head
        
        # Check if head collides with body (excluding the head itself)
        head_collision = head in snake.segments[1:]
        
        # Check if head collides with food
        food_collision = head == food.position
        
        # Check if head collides with walls
        wall_collision = (
            head[0] < 0 or 
            head[0] >= grid_width or 
            head[1] < 0 or 
            head[1] >= grid_height
        )
        
        return {
            "head_collision": head_collision,
            "food_collision": food_collision,
            "wall_collision": wall_collision
        }
    
    @staticmethod
    def check_game_over(snake: Snake, food: Food, grid_width: int, grid_height: int) -> bool:
        """
        Check if the game is over.
        
        Args:
            snake: The Snake object to check collisions for.
            food: The Food object to check collisions with.
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            
        Returns:
            True if the game is over, False otherwise.
        """
        collisions = Collision.check_collision(snake, food, grid_width, grid_height)
        return collisions["head_collision"] or collisions["wall_collision"]
    
    @staticmethod
    def check_food_eaten(snake: Snake, food: Food) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake: The Snake object to check.
            food: The Food object to check.
            
        Returns:
            True if the snake head is at the same position as the food, False otherwise.
        """
        return snake.head == food.position