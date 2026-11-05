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
        self._game_over = False
        self._score = 0
        
    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score value.
        """
        return self._score
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # In a real implementation, this would contain the main game loop
        # For now, we'll simulate a basic game flow
        try:
            # Move the snake
            move_result = self._snake.move()
            if move_result != "Snake moved successfully":
                return f"Game error: {move_result}"
                
            # Check for collisions
            if Collision.check_collision(self._snake, self._food, 
                                       self._grid_width, self._grid_height):
                # Handle collision - either food or boundary/self collision
                if Collision.check_food_collision(self._snake, self._food):
                    # Food collision - grow snake and generate new food
                    grow_result = self._snake.grow()
                    if grow_result != "Snake grew successfully":
                        return f"Game error: {grow_result}"
                        
                    self._score += 10
                    food_result = self._food.generate_food()
                    if food_result != "Food generated successfully":
                        return f"Game error: {food_result}"
                else:
                    # Boundary or self collision - game over
                    self._game_over = True
                    return "Game over: Snake collided with boundary or itself"
                    
            return "Game running successfully"
            
        except Exception as e:
            return f"Error occurred during game execution: {str(e)}"
            
    def get_game_state(self) -> dict:
        """
        Get the current state of the game.
        
        Returns:
            dict: Dictionary containing current game state information.
        """
        return {
            "snake_segments": self._snake.segments,
            "food_position": self._food.position,
            "score": self._score,
            "game_over": self._game_over
        }
        
    def change_snake_direction(self, direction: Tuple[int, int]) -> str:
        """
        Change the direction of the snake.
        
        Args:
            direction: Tuple (dx, dy) representing the new direction.
            
        Returns:
            str: Status message indicating the result of the direction change.
        """
        return self._snake.change_direction(direction)
        
    def reset_game(self) -> str:
        """
        Reset the game to its initial state.
        
        Returns:
            str: Status message indicating the result of the reset operation.
        """
        self._snake = Snake()
        self._food = Food(self._grid_width, self._grid_height)
        self._game_over = False
        self._score = 0
        return "Game reset successfully"