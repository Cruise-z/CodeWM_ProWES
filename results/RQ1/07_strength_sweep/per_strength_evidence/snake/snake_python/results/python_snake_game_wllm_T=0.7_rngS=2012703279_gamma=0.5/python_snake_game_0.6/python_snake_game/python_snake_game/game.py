"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle and coordinates
between the snake, food, and collision detection components.
"""

from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game loop and state management."""
    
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
            
            # Check for collisions
            collision_result = Collision.check_collision(
                self._snake, self._food, self._grid_width, self._grid_height
            )
            
            # If collision occurred, check if it's with food or self/boundary
            if collision_result:
                # Check if it's food collision (snake grows)
                if self._snake.head == self._food.position:
                    # Grow the snake
                    grow_result = self._snake.grow()
                    
                    # Generate new food
                    food_result = self._food.generate_food()
                    
                    # Return success if all operations succeeded
                    if "successfully" in move_result and "successfully" in grow_result and "successfully" in food_result:
                        return "Game running successfully"
                    else:
                        return "Error during game operations"
                else:
                    # Game over due to self-collision or boundary collision
                    self._game_over = True
                    return "Game over: Snake collided with itself or boundary"
            
            # If no collision, continue game
            return "Game running successfully"
            
        except Exception as e:
            return f"Error occurred during game execution: {str(e)}"
            
    @property
    def snake(self) -> Snake:
        """
        Get the snake instance.
        
        Returns:
            Snake: The snake instance.
        """
        return self._snake
        
    @property
    def food(self) -> Food:
        """
        Get the food instance.
        
        Returns:
            Food: The food instance.
        """
        return self._food
        
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if game is over, False otherwise.
        """
        return self._game_over