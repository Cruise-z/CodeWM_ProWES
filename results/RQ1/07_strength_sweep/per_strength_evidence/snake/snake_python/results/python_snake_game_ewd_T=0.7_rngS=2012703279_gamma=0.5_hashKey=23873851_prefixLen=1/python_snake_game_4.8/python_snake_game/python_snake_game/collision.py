"""
Collision detection implementation for the Snake game.

This module contains the Collision class which handles all collision
detection logic including snake self-collision and food consumption.
"""

from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection for the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay.
    """
    
    @staticmethod
    def check_collision(snake: Snake, food: Food, grid_width: int, grid_height: int) -> dict:
        """
        Check all types of collisions for the current game state.
        
        Args:
            snake: The snake object to check collisions for
            food: The food object to check collisions with
            grid_width: Width of the game grid in cells
            grid_height: Height of the game grid in cells
            
        Returns:
            Dictionary containing collision results with keys:
            - 'snake_self_collision': bool, True if snake collides with itself
            - 'food_consumption': bool, True if snake head eats food
            - 'boundary_collision': bool, True if snake hits grid boundary
        """
        # Get snake head position
        head = snake.head
        
        # Check self-collision (head collides with any body segment)
        snake_self_collision = head in snake.segments[1:]
        
        # Check food consumption
        food_consumption = head == food.position
        
        # Check boundary collision
        boundary_collision = (
            head[0] < 0 or 
            head[0] >= grid_width or 
            head[1] < 0 or 
            head[1] >= grid_height
        )
        
        return {
            'snake_self_collision': snake_self_collision,
            'food_consumption': food_consumption,
            'boundary_collision': boundary_collision
        }
    
    @staticmethod
    def check_snake_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake object to check
            
        Returns:
            True if snake head collides with any body segment, False otherwise
        """
        if not snake.segments:
            return False
            
        head = snake.head
        # Check if head position matches any body segment (excluding head itself)
        return head in snake.segments[1:]
    
    @staticmethod
    def check_food_consumption(snake: Snake, food: Food) -> bool:
        """
        Check if the snake has consumed the food.
        
        Args:
            snake: The snake object to check
            food: The food object to check against
            
        Returns:
            True if snake head is at the same position as food, False otherwise
        """
        return snake.head == food.position
    
    @staticmethod
    def check_boundary_collision(snake: Snake, grid_width: int, grid_height: int) -> bool:
        """
        Check if the snake has hit the boundary of the game grid.
        
        Args:
            snake: The snake object to check
            grid_width: Width of the game grid in cells
            grid_height: Height of the game grid in cells
            
        Returns:
            True if snake head is outside the grid boundaries, False otherwise
        """
        head = snake.head
        return (
            head[0] < 0 or 
            head[0] >= grid_width or 
            head[1] < 0 or 
            head[1] >= grid_height
        )