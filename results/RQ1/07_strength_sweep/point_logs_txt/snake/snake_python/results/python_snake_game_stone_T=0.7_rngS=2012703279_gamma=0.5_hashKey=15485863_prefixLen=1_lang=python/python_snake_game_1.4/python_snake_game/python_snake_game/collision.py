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
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as snake-food collisions,
    snake-wall collisions, and snake-self collisions.
    """
    
    def __init__(self, grid_width: int, grid_height: int, segment_size: int = 20) -> None:
        """
        Initialize a new Collision instance.
        
        Args:
            grid_width: The width of the game grid in segments
            grid_height: The height of the game grid in segments
            segment_size: The width and height of each grid segment in pixels
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
    
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake object to check collision for
            food: The Food object to check collision with
            
        Returns:
            True if the snake's head is at the same position as the food,
            False otherwise
        """
        snake_head = snake.get_head_position()
        food_position = food.get_position()
        return snake_head == food_position
    
    def check_wall_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake object to check collision for
            
        Returns:
            True if the snake's head is outside the game boundaries,
            False otherwise
        """
        head_x, head_y = snake.get_head_position()
        
        # Check if head is outside the grid boundaries
        if (head_x < 0 or 
            head_x >= self.grid_width * self.segment_size or 
            head_y < 0 or 
            head_y >= self.grid_height * self.segment_size):
            return True
        return False
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check collision for
            
        Returns:
            True if the snake's head has collided with any of its body segments,
            False otherwise
        """
        return snake.check_self_collision()
    
    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check all possible collisions for the current game state.
        
        This method combines all collision checks into a single method
        for convenience during game loop execution.
        
        Args:
            snake: The Snake object to check collisions for
            food: The Food object to check collisions with
            
        Returns:
            True if any collision has occurred, False otherwise
        """
        return (self.check_food_collision(snake, food) or 
                self.check_wall_collision(snake) or 
                self.check_self_collision(snake))