"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """Orchestrates the main game logic and flow."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the game with default grid dimensions.
        
        Args:
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.snake = Snake()
        self.food = Food(grid_width, grid_height)
        self.collision = Collision(grid_width, grid_height)
        self.score = 0
        self.game_over = False
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # In a real implementation, this would contain the main game loop
        # For now, we'll simulate a simple game flow
        try:
            # Move the snake
            self.snake.move()
            
            # Check for collisions
            collision_result = self.collision.check_collision(self.snake, self.food)
            
            # Handle collision results
            if collision_result == "wall" or collision_result == "self":
                self.game_over = True
                return "Game over! Snake collided with wall or itself."
            elif collision_result == "food":
                # Grow the snake and generate new food
                self.snake.grow()
                self.score += 1
                self.food.generate_food(self.snake.get_body_positions())
            
            # Return success status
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
            "snake_body": self.snake.get_body_positions(),
            "food_position": self.food.get_position(),
            "score": self.score,
            "game_over": self.game_over
        }
    
    def set_snake_direction(self, direction: Tuple[int, int]) -> None:
        """
        Set the direction of the snake movement.
        
        Args:
            direction: A tuple (dx, dy) representing the new direction.
        """
        self.snake.change_direction(direction)
    
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self.snake = Snake()
        self.food = Food(self.grid_width, self.grid_height)
        self.score = 0
        self.game_over = False