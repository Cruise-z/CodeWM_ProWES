"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and manages the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Manages the overall game state and execution flow.
    
    This class orchestrates the game components, handles user input,
    updates game state, and renders the game screen.
    """
    
    def __init__(self, width: int = 800, height: int = 600, segment_size: int = 20) -> None:
        """
        Initialize the game with specified dimensions and segment size.
        
        Args:
            width: The width of the game window in pixels
            height: The height of the game window in pixels
            segment_size: The size of each grid segment in pixels
        """
        self.width = width
        self.height = height
        self.segment_size = segment_size
        
        # Calculate grid dimensions based on window size and segment size
        self.grid_width = width // segment_size
        self.grid_height = height // segment_size
        
        # Initialize game components
        self.snake = Snake((segment_size, segment_size), segment_size)
        self.food = Food(self.grid_width, self.grid_height, segment_size)
        self.collision = Collision()
        
        # Game state
        self.running = False
        self.score = 0
        self.clock = pygame.time.Clock()
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        Initializes the pygame window, handles events, updates game state,
        and renders the game screen until the game is terminated.
        """
        # Initialize pygame display
        pygame.display.set_mode((self.width, self.height))
        pygame.display.set_caption("Python Snake Game")
        
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update()
            
            # Render game
            self._render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
            
        pygame.quit()
        
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for snake direction control.
        
        Args:
            key: The pressed key code
        """
        # Map keys to directions
        key_directions = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Change direction if valid key pressed
        if key in key_directions:
            self.snake.change_direction(key_directions[key])
            
    def _update(self) -> None:
        """
        Update game state including snake movement and collision detection.
        """
        # Move the snake
        self.snake.move()
        
        # Check for food collision
        if self.collision.check_food_collision(self.snake, self.food):
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 1
            
        # Check for boundary collision
        if self.collision.check_boundary_collision(self.snake, (self.width, self.height)):
            self.running = False
            
        # Check for self collision
        if self.collision.check_self_collision(self.snake):
            self.running = False
            
    def _render(self) -> None:
        """
        Render the game screen including snake, food, and score.
        """
        # Fill the screen with black
        pygame.display.get_surface().fill((0, 0, 0))
        
        # Draw food
        pygame.draw.rect(
            pygame.display.get_surface(),
            (255, 0, 0),  # Red color
            self.food.get_rect()
        )
        
        # Draw snake
        for segment in self.snake.segments:
            pygame.draw.rect(
                pygame.display.get_surface(),
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
            
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        pygame.display.get_surface().blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()