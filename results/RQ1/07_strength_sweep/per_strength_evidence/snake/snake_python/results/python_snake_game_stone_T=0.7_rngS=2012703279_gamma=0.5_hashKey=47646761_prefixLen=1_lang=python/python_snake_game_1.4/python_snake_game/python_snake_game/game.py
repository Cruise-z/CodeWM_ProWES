"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle and manages the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game lifecycle.
    
    This class handles game initialization, the main game loop, input handling,
    and game state management including win/lose conditions.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with specified screen dimensions.
        
        Args:
            screen_width: Width of the game screen in pixels.
            screen_height: Height of the game screen in pixels.
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._screen = None
        self._clock = None
        self._snake = None
        self._food = None
        self._collision = None
        self._game_running = False
        
    def _initialize_pygame(self) -> None:
        """Initialize pygame and create the game window."""
        pygame.init()
        self._screen = pygame.display.set_mode((self._screen_width, self._screen_height))
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
    def _setup_game_elements(self) -> None:
        """Set up the game elements: snake, food, and collision detector."""
        self._snake = Snake()
        self._food = Food(self._screen_width, self._screen_height)
        self._collision = Collision(self._screen_width, self._screen_height)
        
    def _handle_input(self) -> None:
        """Handle keyboard input for snake direction changes."""
        keys = pygame.key.get_pressed()
        
        # Define direction mappings
        direction_map = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Change direction based on pressed keys
        for key, direction in direction_map.items():
            if keys[key]:
                self._snake.change_direction(direction)
                break  # Only process the first pressed directional key
                
    def _update_game_state(self) -> None:
        """Update the game state including snake movement and collision checks."""
        # Move the snake
        self._snake.move()
        
        # Check for food collision
        if self._collision.check_collision(self._snake, self._food):
            # Grow the snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            
        # Check for boundary collision
        if self._collision.check_boundary_collision(self._snake):
            self._game_running = False
            
        # Check for self collision
        if self._collision.check_self_collision(self._snake):
            self._game_running = False
            
    def _draw_game(self) -> None:
        """Draw all game elements to the screen."""
        # Fill the screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._screen, 
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], 10, 10)
            )
            
        # Draw the food
        food_pos = self._food.position
        pygame.draw.rect(
            self._screen, 
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], 10, 10)
        )
        
        # Update the display
        pygame.display.flip()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating successful completion.
        """
        # Initialize game components
        self._initialize_pygame()
        self._setup_game_elements()
        self._game_running = True
        
        # Main game loop
        while self._game_running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._game_running = False
                    
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_game()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
            
        # Clean up
        pygame.quit()
        
        return "Game completed successfully"