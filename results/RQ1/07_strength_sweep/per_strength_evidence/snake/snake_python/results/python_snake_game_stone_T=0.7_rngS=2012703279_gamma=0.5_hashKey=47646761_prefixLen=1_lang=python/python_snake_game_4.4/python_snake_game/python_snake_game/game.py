"""
Game orchestration module for the Python Snake Game.

This module contains the Game class which orchestrates the game lifecycle,
managing the snake, food, and collision detection.
"""

import pygame
from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the snake game lifecycle.
    
    This class manages the game state, including the snake, food, and
    collision detection. It handles the game loop and user input.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the game with specified grid dimensions.
        
        Args:
            grid_width: Width of the game grid (default: 20)
            grid_height: Height of the game grid (default: 15)
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        
        # Initialize game objects
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        
        # Game state
        self._score = 0
        self._game_over = False
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Handles game events, updates game state, and manages the display.
        
        Returns:
            str: Game status message
        """
        # Initialize pygame
        pygame.init()
        
        # Set up display
        cell_size = 30
        screen_width = self._grid_width * cell_size
        screen_height = self._grid_height * cell_size
        screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up clock for consistent frame rate
        clock = pygame.time.Clock()
        
        # Game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle arrow key presses for snake direction
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_game(screen, cell_size)
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        
        return f"Game Over! Final Score: {self._score}"
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if self._collision.check_game_over(self._snake, self._food):
            self._game_over = True
            return
            
        # Check if snake ate food
        if self._collision.check_collision(self._snake, self._food):
            # Grow snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
    
    def _draw_game(self, screen: pygame.Surface, cell_size: int) -> None:
        """
        Draw the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on
            cell_size: Size of each grid cell in pixels
        """
        # Fill screen with black background
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            x, y = segment
            pygame.draw.rect(
                screen, 
                (0, 255, 0),  # Green color
                (x * cell_size, y * cell_size, cell_size, cell_size)
            )
        
        # Draw food
        food_x, food_y = self._food.position
        pygame.draw.rect(
            screen,
            (255, 0, 0),  # Red color
            (food_x * cell_size, food_y * cell_size, cell_size, cell_size)
        )
        
        # Update display
        pygame.display.flip()
    
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score
        """
        return self._score
        
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise
        """
        return self._game_over