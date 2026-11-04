"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Optional
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game lifecycle.
    
    This class manages the game state, handles user input, updates game objects,
    and determines game outcomes.
    """
    
    def __init__(self, width: int = 20, height: int = 20):
        """
        Initialize the game with specified dimensions.
        
        Args:
            width: Width of the game grid.
            height: Height of the game grid.
        """
        self._width = width
        self._height = height
        self._snake = Snake()
        self._food = Food(width, height)
        self._game_over = False
        self._score = 0
        
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score of the game.
        """
        return self._score
    
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if successful.
        """
        # Initialize pygame
        pygame.init()
        
        # Set up display
        cell_size = 20
        screen = pygame.display.set_mode((self._width * cell_size, self._height * cell_size))
        pygame.display.set_caption("Python Snake Game")
        clock = pygame.time.Clock()
        
        # Game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle direction changes
                    if event.key == pygame.K_UP:
                        self._snake.change_direction("UP")
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction("DOWN")
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction("LEFT")
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction("RIGHT")
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw(screen, cell_size)
            
            # Control game speed
            clock.tick(10)
        
        # Clean up
        pygame.quit()
        
        if self._game_over:
            return f"Game Over! Final Score: {self._score}"
        return None
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision checking, and food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if Collision.check_collision(
            self._snake, 
            self._food, 
            self._width, 
            self._height
        ):
            self._game_over = True
            return
        
        # Check if food was eaten
        if Collision.check_food_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            # Increase score
            self._score += 1
            # Generate new food
            self._food.generate_food()
    
    def _draw(self, screen: pygame.Surface, cell_size: int) -> None:
        """
        Draw the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on.
            cell_size: Size of each grid cell in pixels.
        """
        # Fill screen with black
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.body:
            pygame.draw.rect(
                screen,
                (0, 255, 0),  # Green color
                (segment[0] * cell_size, segment[1] * cell_size, cell_size, cell_size)
            )
        
        # Draw food
        pygame.draw.rect(
            screen,
            (255, 0, 0),  # Red color
            (
                self._food.position[0] * cell_size,
                self._food.position[1] * cell_size,
                cell_size, cell_size
            )
        )
        
        # Update display
        pygame.display.flip()