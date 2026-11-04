"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake and various game elements.
"""

from typing import List, Tuple
from .snake import Snake
from .food import Food


class Collision:
    """Handles collision detection in the game."""
    
    @staticmethod
    def check_collision(snake: Snake, food: Food, grid_size: Tuple[int, int]) -> dict:
        """
        Check for collisions between snake and food, and snake and walls.
        
        Args:
            snake: The snake object to check collisions for
            food: The food object to check collisions with
            grid_size: The dimensions of the game grid (width, height)
            
        Returns:
            Dictionary containing collision status and type:
            {
                'snake_food_collision': bool,
                'snake_wall_collision': bool,
                'snake_self_collision': bool
            }
        """
        # Get snake head position
        snake_head = snake.get_head()
        
        # Check if snake ate food
        food_position = food.get_position()
        snake_food_collision = snake_head == food_position
        
        # Check if snake hit wall
        snake_wall_collision = (
            snake_head[0] < 0 or 
            snake_head[0] >= grid_size[0] or 
            snake_head[1] < 0 or 
            snake_head[1] >= grid_size[1]
        )
        
        # Check if snake hit itself
        snake_body = snake.get_body()
        snake_self_collision = snake_head in snake_body[1:]
        
        return {
            'snake_food_collision': snake_food_collision,
            'snake_wall_collision': snake_wall_collision,
            'snake_self_collision': snake_self_collision
        }
    
    @staticmethod
    def check_game_over(snake: Snake, food: Food, grid_size: Tuple[int, int]) -> bool:
        """
        Determine if the game is over based on collision states.
        
        Args:
            snake: The snake object to check collisions for
            food: The food object to check collisions with
            grid_size: The dimensions of the game grid (width, height)
            
        Returns:
            True if game is over, False otherwise
        """
        collision_result = Collision.check_collision(snake, food, grid_size)
        return (
            collision_result['snake_wall_collision'] or 
            collision_result['snake_self_collision']
        )