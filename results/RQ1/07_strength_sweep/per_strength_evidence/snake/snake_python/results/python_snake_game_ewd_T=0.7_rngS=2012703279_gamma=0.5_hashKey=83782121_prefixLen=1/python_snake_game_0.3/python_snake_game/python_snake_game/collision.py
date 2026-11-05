"""
Collision detection implementation for the Python Snake Game.

This module provides functionality to detect collisions between game entities
such as the snake and food, as well as boundaries and self-collisions.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection logic for the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, including food collection,
    boundary collisions, and self-collisions.
    """

    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake instance to check collision for
            food: The Food instance to check collision against
            
        Returns:
            True if the snake's head is at the same position as the food,
            False otherwise
        """
        if not snake.is_alive or food.is_eaten:
            return False
            
        return snake.head == food.position

    @staticmethod
    def check_boundary_collision(snake: Snake, boundaries: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake instance to check collision for
            boundaries: Game area dimensions as (width, height)
            
        Returns:
            True if collision with boundaries occurred, False otherwise
        """
        return snake.check_collision(boundaries)

    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check collision for
            
        Returns:
            True if self-collision occurred, False otherwise
        """
        # This method is essentially a wrapper around the snake's built-in collision check
        # but we'll keep it here to maintain consistency with the design
        return not snake.is_alive

    @staticmethod
    def check_collisions(snake: Snake, food: Food, boundaries: Tuple[int, int]) -> List[str]:
        """
        Check all possible collision scenarios for the current game state.
        
        Args:
            snake: The Snake instance to check collisions for
            food: The Food instance to check collisions against
            boundaries: Game area dimensions as (width, height)
            
        Returns:
            List of collision types that occurred, e.g., ['boundary', 'food']
        """
        collisions = []
        
        # Check food collision
        if Collision.check_food_collision(snake, food):
            collisions.append('food')
            
        # Check boundary collision
        if Collision.check_boundary_collision(snake, boundaries):
            collisions.append('boundary')
            
        # Check self collision
        if Collision.check_self_collision(snake):
            collisions.append('self')
            
        return collisions