"""
Game orchestration module for the Python Snake Game.

This module manages the overall game lifecycle, including initializing
game components, handling game events, and running the main game loop.
"""

import pygame
from typing import Tuple, Optional
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Orchestrates the snake game components and manages the game lifecycle.
    
    This class handles the initialization of game elements, the main game loop,
    and event processing.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the game with specified grid dimensions.
        
        Args:
            grid_width: The width of the game grid (default: 20)
            grid_height: The height of the game grid (default: 15)
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        
        # Initialize game components
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        
        # Game state
        self._running = False
        self._score = 0
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Initializes pygame, sets up the display, and runs the game loop
        until the game ends.
        
        Returns:
            str: Game status message indicating the outcome
        """
        # Initialize pygame
        pygame.init()
        
        # Set up display
        screen_width = self._grid_width * 20  # Each cell is 20 pixels wide
        screen_height = self._grid_height * 20  # Each cell is 20 pixels tall
        screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Start the game loop
        self._running = True
        while self._running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update()
            
            # Render the game
            self._render(screen)
            
            # Control the frame rate
            clock.tick(10)  # 10 FPS
        
        # Clean up pygame resources
        pygame.quit()
        
        return f"Game Over! Final Score: {self._score}"
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input to control the snake.
        
        Args:
            key: The pressed key code
        """
        # Define direction mappings
        direction_map = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Update snake direction if valid key was pressed
        if key in direction_map:
            self._snake.change_direction(direction_map[key])
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This includes moving the snake, checking for collisions,
        and handling food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if self._collision.check_game_over(self._snake):
            self._running = False
            return
            
        # Check if snake ate the food
        if self._collision.check_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            
            # Increase score
            self._score += 10
            
            # Regenerate food at new position
            self._food.regenerate_food(self._snake.get_segments())
    
    def _render(self, screen: pygame.Surface) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: The pygame surface to draw on
        """
        # Fill the screen with black
        screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self._snake.get_segments():
            x, y = segment
            pygame.draw.rect(
                screen,
                (0, 255, 0),  # Green color
                pygame.Rect(x * 20, y * 20, 20, 20)
            )
        
        # Draw the food
        food_x, food_y = self._food.get_position()
        pygame.draw.rect(
            screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_x * 20, food_y * 20, 20, 20)
        )
        
        # Update the display
        pygame.display.flip()