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
    """
    Main game controller that orchestrates the Snake game logic.
    
    This class manages the game state, including the snake, food, and
    collision detection. It controls the game loop and determines game outcomes.
    """

    def __init__(self, grid_width: int = 20, grid_height: int = 20):
        """
        Initialize the Game with specified grid dimensions.
        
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
        # In a real implementation, this would contain the main game loop
        # For now, we'll simulate a basic game flow
        try:
            # Initialize game state
            self._reset_game()
            
            # Simulate some game actions
            self._snake.move()
            self._check_collisions()
            
            if not self._game_over:
                self._score += 1
                return "success"
            else:
                return "game_over"
                
        except Exception as e:
            print(f"An error occurred during game execution: {e}")
            return "error"

    def _reset_game(self) -> None:
        """Reset the game state to initial conditions."""
        self._snake.reset()
        self._food.regenerate_food(self._snake.segments)
        self._game_over = False
        self._score = 0

    def _check_collisions(self) -> None:
        """Check for collisions and update game state accordingly."""
        # Check boundary collision
        if self._collision.check_boundary_collision(self._snake):
            self._game_over = True
            return
            
        # Check self collision
        if self._collision.check_self_collision(self._snake):
            self._game_over = True
            return
            
        # Check food collision
        if self._collision.check_food_collision(self._snake, self._food):
            self._snake.grow()
            self._food.regenerate_food(self._snake.segments)
            self._score += 10

    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: Current score of the game.
        """
        return self._score

    def get_game_over_status(self) -> bool:
        """
        Get the current game over status.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_over

    def move_snake(self, direction: Tuple[int, int]) -> None:
        """
        Move the snake in the specified direction.
        
        Args:
            direction: Direction tuple (dx, dy) for movement.
        """
        self._snake.change_direction(direction)
        self._snake.move()

    def get_snake_segments(self) -> list:
        """
        Get the current segments of the snake.
        
        Returns:
            list: List of tuples representing snake segments.
        """
        return self._snake.segments

    def get_food_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple[int, int]: Position of the food as (x, y).
        """
        return self._food.position