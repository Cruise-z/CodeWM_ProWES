```python
## python_snake_game/game.py
"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game.
    
    This class manages the game loop, handles user input,
    updates game state, and renders the game elements.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with screen dimensions and segment size.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment in pixels
        """
        # Game configuration
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Game state
        self.screen = None
        self.clock = None
        self.running = False
        
        # Game entities
        self.snake = None
        self.food = None
        self.collision = None
        
        # Initialize game objects
        self._initialize_game_objects()
        
    def _initialize_game_objects(self) -> None:
        """Initialize all game objects."""
        # Create game entities
        initial_snake_position = (self.screen_width // 2, self.screen_height // 2)
        self.snake = Snake(initial_snake_position, self.segment_size)
        self.food = Food(self.screen_width, self.screen_height, self.segment_size)
        self.collision = Collision(self.segment_size)
        
    def _handle_events(self) -> None:
        """Handle pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                # Handle arrow key inputs for snake direction
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((1, 0))
                    
    def _update(self) -> None:
        """Update game state."""
        # Move the snake
        self.snake.move()
        
        # Check if snake ate food
        if self.collision.check_collision(self.snake.head, self.food.get_position()):
            # Grow the snake
            self.snake.grow()
            # Generate new food
            self.food.generate_food()
            
        # Check for self collision
        if self.collision.check_self_collision(self.snake.get_segments()):
            self.running = False
            
    def _draw(self) -> None:
        """Draw all game elements."""
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_segments():
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
            
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            self.screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
        )
        
        # Update display
        pygame.display.flip()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result
        """
        # Initialize pygame
        pygame.init()
        
        # Create screen
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Create clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Set running flag to True
        self.running = True
        
        # Main game loop
        while self.running:
            # Handle events
            self._handle_events()
            
            # Update game state
            self._update()
            
            # Draw everything
            self._draw()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
            
        # Clean up
        pygame.quit()
        
        return "Game ended successfully"