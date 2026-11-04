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
    """Orchestrates the main game logic and flow."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the game with default grid dimensions.
        
        Args:
            grid_width: Width of the game grid (default: 20).
            grid_height: Height of the game grid (default: 15).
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
        # For now, we'll simulate a simple game run
        self._game_over = False
        
        # Simulate one game step
        self._update_game_state()
        
        # Check if game is over
        if self._game_over:
            return "Game over"
        else:
            return "Game completed successfully"
            
    def _update_game_state(self) -> None:
        """
        Update the game state for one iteration.
        
        This method handles snake movement, collision checking, and food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_type = Collision.check_collision(
            self._snake, 
            self._food, 
            self._grid_width, 
            self._grid_height
        )
        
        # Handle different collision types
        if collision_type == "wall" or collision_type == "self":
            self._game_over = True
        elif collision_type == "food":
            # Grow the snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            
    def get_game_state(self) -> dict:
        """
        Get the current state of the game.
        
        Returns:
            dict: Dictionary containing current game state information.
        """
        return {
            "snake_segments": self._snake.segments,
            "food_position": self._food.position,
            "game_over": self._game_over
        }
        
    def change_snake_direction(self, direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            direction: Tuple (dx, dy) representing the new direction.
        """
        self._snake.change_direction(direction)
        
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake.reset()
        self._food.reset(self._grid_width, self._grid_height)
        self._game_over = False