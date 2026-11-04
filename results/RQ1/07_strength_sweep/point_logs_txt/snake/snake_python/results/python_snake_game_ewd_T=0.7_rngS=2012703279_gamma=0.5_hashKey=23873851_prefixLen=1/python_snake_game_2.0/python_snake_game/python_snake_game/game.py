"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game logic.
    
    This class manages the game state, including the snake, food,
    and collision detection. It handles the game loop and determines
    when the game should end.
    """

    def __init__(self, grid_width: int = 20, grid_height: int = 20):
        """
        Initialize the game with default grid dimensions.
        
        Args:
            grid_width: Width of the game grid (default: 20)
            grid_height: Height of the game grid (default: 20)
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._game_over = False
        self._score = 0

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # In a real implementation, this would contain the main game loop
        # For now, we'll simulate a basic game flow
        try:
            # Simulate one game tick
            self._update_game_state()
            
            # Check if game is over
            if self._game_over:
                return "game_over"
                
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
        if (Collision.check_wall_collision(self._snake, self._grid_width, self._grid_height) or
            Collision.check_self_collision(self._snake)):
            self._game_over = True
            return
            
        # Check if food is eaten
        if Collision.check_food_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            
            # Increase score
            self._score += 1
            
            # Generate new food
            self._food.generate_food()

    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score of the game
        """
        return self._score

    @property
    def snake(self) -> Snake:
        """
        Get the snake instance.
        
        Returns:
            The snake object in the game
        """
        return self._snake

    @property
    def food(self) -> Food:
        """
        Get the food instance.
        
        Returns:
            The food object in the game
        """
        return self._food

    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over