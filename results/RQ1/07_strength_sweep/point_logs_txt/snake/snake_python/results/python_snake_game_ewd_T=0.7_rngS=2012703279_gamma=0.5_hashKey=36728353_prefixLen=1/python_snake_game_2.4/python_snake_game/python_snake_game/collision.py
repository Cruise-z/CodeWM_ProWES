"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake and various game elements.
"""

from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """Handles collision detection in the game."""
    
    @staticmethod
    def check_collision(snake: Snake, food: Food, 
                       grid_size: Tuple[int, int]) -> dict:
        """
        Check for collisions between the snake and game elements.
        
        Args:
            snake: The snake object to check collisions for
            food: The food object to check collisions with
            grid_size: The dimensions of the game grid (width, height)
            
        Returns:
            Dictionary containing collision information:
            - head_collision: bool, True if snake head collides with body
            - food_collision: bool, True if snake head collides with food
            - wall_collision: bool, True if snake head hits grid boundaries
        """
        # Get snake head position
        head = snake.get_head()
        head_x, head_y = head
        
        # Check if snake head hits the walls
        grid_width, grid_height = grid_size
        wall_collision = (
            head_x < 0 or 
            head_x >= grid_width or 
            head_y < 0 or 
            head_y >= grid_height
        )
        
        # Check if snake head collides with food
        food_pos = food.get_position()
        food_collision = head == food_pos
        
        # Check if snake head collides with its own body
        body = snake.get_body()[1:]  # Exclude head from body check
        head_collision = head in body
        
        return {
            "head_collision": head_collision,
            "food_collision": food_collision,
            "wall_collision": wall_collision
        }
        
    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake's head collides with its own body.
        
        Args:
            snake: The snake object to check
            
        Returns:
            True if head collides with body, False otherwise
        """
        head = snake.get_head()
        body = snake.get_body()[1:]  # Exclude head from body check
        return head in body
        
    @staticmethod
    def check_wall_collision(snake: Snake, grid_size: Tuple[int, int]) -> bool:
        """
        Check if the snake's head hits the grid boundaries.
        
        Args:
            snake: The snake object to check
            grid_size: The dimensions of the game grid (width, height)
            
        Returns:
            True if head hits wall, False otherwise
        """
        head = snake.get_head()
        head_x, head_y = head
        grid_width, grid_height = grid_size
        return (
            head_x < 0 or 
            head_x >= grid_width or 
            head_y < 0 or 
            head_y >= grid_height
        )
        
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake: The snake object to check
            food: The food object to check
            
        Returns:
            True if head collides with food, False otherwise
        """
        head = snake.get_head()
        food_pos = food.get_position()
        return head == food_pos