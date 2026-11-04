"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection systems.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game logic.
    
    This class manages the game state, including the snake, food,
    and collision detection, and controls the main game loop.
    """

    def __init__(self, grid_width: int = 20, grid_height: int = 20):
        """
        Initialize the game with default grid dimensions.
        
        Args:
            grid_width: Width of the game grid (default: 20).
            grid_height: Height of the game grid (default: 20).
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake([(grid_width // 2, grid_height // 2)])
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
        # In a real implementation, this would contain the main game loop
        # For now, we'll simulate a simple game run
        try:
            # Simulate one game tick
            self._update_game_state()
            return "success"
        except Exception as e:
            print(f"An error occurred during game execution: {e}")
            return "error"

    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision checking,
        and food consumption logic.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if (self._collision.check_wall_collision(self._snake) or 
            self._collision.check_self_collision(self._snake)):
            self._game_over = True
            return
            
        # Check if snake ate the food
        if self._collision.check_food_collision(self._snake, self._food):
            self._snake.grow()
            self._food.generate_food()
            self._score += 1

    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: Current score of the game.
        """
        return self._score

    @property
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_over

    @property
    def snake(self) -> Snake:
        """
        Get the snake instance.
        
        Returns:
            Snake: The snake instance in the game.
        """
        return self._snake

    @property
    def food(self) -> Food:
        """
        Get the food instance.
        
        Returns:
            Food: The food instance in the game.
        """
        return self._food

    @property
    def collision(self) -> Collision:
        """
        Get the collision detection instance.
        
        Returns:
            Collision: The collision detection instance.
        """
        return self._collision