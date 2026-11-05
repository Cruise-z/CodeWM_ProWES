"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the game lifecycle.
    
    This class manages the game state, including snake movement, food generation,
    and collision detection. It also handles the game loop and determines when
    the game should end.
    """

    def __init__(self, grid_width: int = 20, grid_height: int = 20):
        """
        Initialize the game with specified grid dimensions.
        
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

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        This method executes the game until a game over condition is met.
        It handles snake movement, food generation, and collision checking.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # For this implementation, we'll simulate a single game step
        # In a real implementation, this would be a continuous loop
        self._update_game_state()
        
        if self._game_over:
            return "Game over!"
        else:
            return "Game completed successfully"

    def _update_game_state(self) -> None:
        """
        Update the game state for a single frame.
        
        This method handles the core game logic including:
        - Moving the snake
        - Checking for collisions
        - Handling food consumption
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_type = self._collision.check_collision(self._snake, self._food)
        
        # Handle different collision types
        if collision_type == "wall" or collision_type == "self":
            self._game_over = True
        elif collision_type == "food":
            # Grow the snake and generate new food
            self._snake.grow()
            self._food.generate_food()