"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the game logic and manages the game state."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the game with default settings.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(self._snake, self._food)
        self._game_over = False
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # In a real implementation, this would contain the main game loop
        # For now, we'll simulate a basic game flow
        if self._game_over:
            return "game_over"
            
        # Move the snake
        move_result = self._snake.move()
        if move_result != "success":
            return move_result
            
        # Check for collisions
        if self._collision.check_collision():
            self._game_over = True
            return "game_over"
            
        # Check for food collision
        if self._collision.check_food_collision():
            # Grow the snake
            grow_result = self._snake.grow()
            if grow_result != "success":
                return grow_result
                
            # Generate new food
            food_result = self._food.generate_food()
            if food_result != "success":
                return food_result
                
        return "success"
        
    def change_snake_direction(self, direction: Tuple[int, int]) -> str:
        """
        Change the direction of the snake.
        
        Args:
            direction: Tuple (dx, dy) representing the new direction.
            
        Returns:
            str: Status message indicating success.
        """
        return self._snake.change_direction(direction)
        
    def get_game_state(self) -> dict:
        """
        Get the current state of the game.
        
        Returns:
            dict: Dictionary containing the game state information.
        """
        return {
            "snake_segments": self._snake.segments,
            "food_position": self._food.position,
            "game_over": self._game_over
        }