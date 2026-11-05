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
    """
    Main game class that orchestrates the Snake game logic.
    
    This class manages the game state, including the snake, food,
    and collision detection. It controls the game loop and determines
    the outcome of the game.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 20) -> None:
        """
        Initialize the Game with a grid size and create game objects.
        
        Args:
            grid_width: The width of the game grid (default: 20).
            grid_height: The height of the game grid (default: 20).
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._game_over = False
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # In a real implementation, this would contain the main game loop
        # For now, we'll simulate a basic game flow for testing purposes
        self._handle_input()
        self._update_game_state()
        
        # Simple test logic - check if game is over
        if self._game_over:
            return "game_over"
        else:
            return "success"
    
    def _handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        
        In a full implementation, this would capture keyboard input.
        For now, it demonstrates the concept.
        """
        # This is a placeholder for input handling
        # In a real implementation, this would process user input
        pass
    
    def _update_game_state(self) -> None:
        """
        Update the game state based on current inputs and logic.
        
        This method moves the snake, checks for collisions, and
        handles food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collision with food
        if Collision.check_collision_with_food(self._snake, self._food):
            self._snake.grow()
            self._food.generate_food()
        
        # Check for collisions with boundaries
        if Collision.check_collision_with_boundaries(
            self._snake, self._grid_width, self._grid_height
        ):
            self._game_over = True
        
        # Check for collisions with self
        if Collision.check_collision_with_self(self._snake):
            self._game_over = True