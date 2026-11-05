"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Optional
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game lifecycle.
    
    This class manages the game state, including the snake, food, and
    collision detection, and controls the main game loop.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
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
        
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if successful.
        """
        # Initialize game state
        self._reset_game()
        
        # Main game loop
        while not self._game_over:
            # Process user input (in a real implementation, this would handle
            # keyboard events to change snake direction)
            
            # Move the snake
            self._snake.move()
            
            # Check for collisions
            if (self._collision.check_collision_with_self(self._snake) or
                self._collision.check_collision_with_boundaries(self._snake)):
                self._game_over = True
                return "Game Over"
            
            # Check if snake ate food
            if self._collision.check_food_consumption(self._snake, self._food):
                self._snake.grow()
                self._food.consume()
                self._food.generate_food(self._snake.body)
            
            # In a real implementation, this would update the display
            # For now, we just continue the loop
            
        return None
    
    def _reset_game(self) -> None:
        """
        Reset the game state to initial conditions.
        """
        self._snake.reset()
        self._food.reset()
        self._food.generate_food(self._snake.body)
        self._game_over = False