"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check for collisions between the snake,
    food, and game boundaries.
    """
    
    @staticmethod
    def check_collision(snake: Snake, food: Food, 
                       boundaries: Tuple[int, int]) -> str:
        """
        Check for various types of collisions in the game.
        
        Args:
            snake: The Snake object to check collisions for
            food: The Food object to check collisions with
            boundaries: A tuple (width, height) defining the game area
            
        Returns:
            A string indicating the type of collision:
            - "none" if no collision occurred
            - "food" if the snake ate the food
            - "boundary" if the snake hit a boundary
            - "self" if the snake collided with itself
        """
        # Check boundary collision
        if snake.check_collision(boundaries):
            return "boundary"
        
        # Check self collision
        # We already checked this in snake.check_collision, but for completeness
        # we'll re-check here as per the design interface
        head_x, head_y = snake.head
        screen_width, screen_height = boundaries
        
        # Boundary check
        if (head_x < 0 or head_x >= screen_width or 
            head_y < 0 or head_y >= screen_height):
            return "boundary"
        
        # Self collision check (skip head)
        for segment in snake.body[1:]:
            if segment == snake.head:
                return "self"
        
        # Check food collision
        if snake.head == food.position:
            return "food"
        
        return "none"
    
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake: The Snake object
            food: The Food object
            
        Returns:
            True if collision occurred, False otherwise
        """
        return snake.head == food.position
    
    @staticmethod
    def check_boundary_collision(snake: Snake, 
                                boundaries: Tuple[int, int]) -> bool:
        """
        Check if the snake collides with the game boundaries.
        
        Args:
            snake: The Snake object
            boundaries: A tuple (width, height) defining the game area
            
        Returns:
            True if collision occurred, False otherwise
        """
        return snake.check_collision(boundaries)
    
    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake collides with itself.
        
        Args:
            snake: The Snake object
            
        Returns:
            True if collision occurred, False otherwise
        """
        # This is a simplified version that just checks if head touches body
        # The full implementation is in snake.check_collision
        head = snake.head
        for segment in snake.body[1:]:
            if segment == head:
                return True
        return False