"""
Game orchestration module for the Python Snake Game.

This module handles the overall game lifecycle, including initializing
game components, running the main game loop, and managing game states.
"""

import pygame
from typing import Optional, Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the snake, food, and collision systems.
    
    This class manages the game state, runs the main game loop, and handles
    user input for controlling the snake.
    """
    
    def __init__(self, width: int = 20, height: int = 20):
        """
        Initialize the game with specified dimensions.
        
        Args:
            width: Width of the game grid
            height: Height of the game grid
        """
        self._width = width
        self._height = height
        self._snake = Snake()
        self._food = Food(width, height)
        self._collision = Collision()
        self._running = False
        self._score = 0
        
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score value
        """
        return self._score
    
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Initializes pygame, handles user input, updates game state,
        and renders the game display.
        
        Returns:
            Optional[str]: Game status message or None if successful
        """
        # Initialize pygame
        pygame.init()
        
        # Set up display
        cell_size = 20
        screen_width = self._width * cell_size
        screen_height = self._height * cell_size
        screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up clock for consistent frame rate
        clock = pygame.time.Clock()
        
        # Game loop
        self._running = True
        while self._running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle arrow key inputs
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
            
            # Render the game
            self._render(screen, cell_size)
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        return None
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This includes moving the snake, checking collisions, and handling
        food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Check for food collision
        if self._collision.check_food_collision(self._snake, self._food):
            # Grow the snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            self._score += 10
        
        # Check for any collision (wall or self)
        if self._collision.check_collision(self._snake, self._food, self._width, self._height):
            self._running = False
    
    def _render(self, screen, cell_size: int) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: Pygame surface to render on
            cell_size: Size of each grid cell in pixels
        """
        # Fill screen with black background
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
            (self._food.position[0] * cell_size, self._food.position[1] * cell_size, cell_size, cell_size)
        )
        
        # Update display
        pygame.display.flip()