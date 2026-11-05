"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles collision checks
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
            snake: The Snake object to check collisions for.
            food: The Food object to check collisions against.
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
            
        Returns:
            Dictionary containing collision status information:
            - head_hit_wall: True if snake head hits wall
            - head_hit_self: True if snake head hits itself
            - head_eats_food: True if snake head eats food
        """
        # Get snake head position
        head = snake.head
        
        # Check if head hits wall
        head_hit_wall = (
            head[0] < 0 or 
            head[0] >= grid_width or 
            head[1] < 0 or 
            head[1] >= grid_height
        )
        
        # Check if head hits self (collides with body)
        head_hit_self = head in snake.segments[1:]
        
        # Check if head eats food
        head_eats_food = head == food.position
        
        return {
            "head_hit_wall": head_hit_wall,
            "head_hit_self": head_hit_self,
            "head_eats_food": head_eats_food
        }
        
    @staticmethod
    def check_game_over(snake: Snake, food: Food, grid_width: int, grid_height: int) -> bool:
        """
        Determine if the game is over based on collision conditions.
        
        Args:
            snake: The Snake object to check collisions for.
            food: The Food object to check collisions against.
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
            
        Returns:
            True if game is over (collision occurred), False otherwise.
        """
        collision_results = Collision.check_collision(snake, food, grid_width, grid_height)
        return collision_results["head_hit_wall"] or collision_results["head_hit_self"]
        
    @staticmethod
    def check_food_eaten(snake: Snake, food: Food) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake: The Snake object to check.
            food: The Food object to check against.
            
        Returns:
            True if snake head is at food position, False otherwise.
        """
        return snake.head == food.position