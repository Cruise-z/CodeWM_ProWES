"""
Collision detection module for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay.
    """
    
    @staticmethod
    def check_snake_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake instance to check
            food: The Food instance to check
            
        Returns:
            True if snake head and food occupy the same position, False otherwise
        """
        return snake.head == food.position
    
    @staticmethod
    def check_snake_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check
            
        Returns:
            True if snake has collided with itself, False otherwise
        """
        return snake.check_collision_with_self()
    
    @staticmethod
    def check_snake_boundary_collision(snake: Snake, board_width: int, board_height: int) -> bool:
        """
        Check if the snake has collided with game boundaries.
        
        Args:
            snake: The Snake instance to check
            board_width: Width of the game board
            board_height: Height of the game board
            
        Returns:
            True if snake has collided with boundaries, False otherwise
        """
        return snake.check_collision_with_boundaries(board_width, board_height)
    
    @staticmethod
    def check_game_over(snake: Snake, board_width: int, board_height: int) -> bool:
        """
        Check if the game is over due to collision.
        
        A game is over if the snake collides with itself or with the boundaries.
        
        Args:
            snake: The Snake instance to check
            board_width: Width of the game board
            board_height: Height of the game board
            
        Returns:
            True if game is over, False otherwise
        """
        return (
            Collision.check_snake_self_collision(snake) or
            Collision.check_snake_boundary_collision(snake, board_width, board_height)
        )