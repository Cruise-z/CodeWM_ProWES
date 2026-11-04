"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake and various game elements.
"""

from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """Handles collision detection in the game."""
    
    @staticmethod
    def check_collision(snake: Snake, food: Food, 
                       grid_width: int, grid_height: int) -> dict:
        """
        Check for collisions in the game.
        
        Args:
            snake: The snake object to check collisions for
            food: The food object to check collisions against
            grid_width: The width of the game grid in cells
            grid_height: The height of the game grid in cells
            
        Returns:
            A dictionary containing collision status information:
            - head_collision: True if snake head collides with itself
            - wall_collision: True if snake head hits the grid boundary
            - food_collision: True if snake head collides with food
        """
        # Get snake head position
        head = snake.get_head()
        head_x, head_y = head
        
        # Check wall collision
        wall_collision = (
            head_x < 0 or 
            head_x >= grid_width or 
            head_y < 0 or 
            head_y >= grid_height
        )
        
        # Check self collision (head collides with body)
        body = snake.get_body()
        head_collision = False
        if len(body) > 1:
            # Compare head position with all body segments except the head itself
            for i, segment in enumerate(body):
                if i == 0:
                    continue  # Skip head
                if segment == head:
                    head_collision = True
                    break
        
        # Check food collision
        food_pos = food.get_position()
        food_collision = head == food_pos
        
        return {
            "head_collision": head_collision,
            "wall_collision": wall_collision,
            "food_collision": food_collision
        }
    
    @staticmethod
    def check_game_over(snake: Snake, food: Food, 
                       grid_width: int, grid_height: int) -> bool:
        """
        Check if the game is over due to collision.
        
        Args:
            snake: The snake object to check collisions for
            food: The food object to check collisions against
            grid_width: The width of the game grid in cells
            grid_height: The height of the game grid in cells
            
        Returns:
            True if the game should end due to collision, False otherwise
        """
        collision_results = Collision.check_collision(
            snake, food, grid_width, grid_height
        )
        
        # Game ends if head collides with body or walls
        return collision_results["head_collision"] or collision_results["wall_collision"]
    
    @staticmethod
    def check_food_eaten(snake: Snake, food: Food) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake: The snake object to check
            food: The food object to check
            
        Returns:
            True if snake head is at the same position as food, False otherwise
        """
        collision_results = Collision.check_collision(
            snake, food, 0, 0  # Grid dimensions not needed for this check
        )
        return collision_results["food_collision"]