"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection.
"""

from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the game lifecycle and manages game state."""
    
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
        self._collision = Collision(grid_width, grid_height)
        self._game_over = False
        self._score = 0
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # Initialize game state
        self._game_over = False
        self._score = 0
        
        # Main game loop
        while not self._game_over:
            # Process game logic
            self._update_game_state()
            
            # Check for collisions
            if self._check_collisions():
                self._game_over = True
                break
                
            # Check if snake ate food
            if self._collision.check_food_collision(self._snake, self._food):
                self._eat_food()
                
        return "Game completed successfully"
        
    def _update_game_state(self) -> None:
        """Update the game state by moving the snake."""
        self._snake.move()
        
    def _check_collisions(self) -> bool:
        """
        Check for all types of collisions.
        
        Returns:
            bool: True if any collision occurred, False otherwise.
        """
        # Check wall collision
        if self._collision.check_wall_collision(self._snake):
            return True
            
        # Check self collision
        if self._collision.check_self_collision(self._snake):
            return True
            
        return False
        
    def _eat_food(self) -> None:
        """Handle the event when the snake eats food."""
        # Grow the snake
        self._snake.grow()
        
        # Generate new food
        self._food.generate_food()
        
        # Increase score
        self._score += 1